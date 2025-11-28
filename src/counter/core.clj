(ns counter.core
  (:require [ring.adapter.jetty :refer [run-jetty]]
            [ring.middleware.params :refer [wrap-params]])
  (:gen-class))

;; In-memory state for the counter (use an atom for thread-safety)
(def counter (atom 0))

;; Handler for the root path: serves the HTML
(defn root-handler [_]
  {:status 200
   :headers {"Content-Type" "text/html"}
   :body (slurp "resources/public/index.html")})  ; Assumes index.html is in the project root

;; Handler for increment: increments and returns HTML patch
(defn increment-handler [_]
  (swap! counter inc)
  {:status 200
   :headers {"Content-Type" "text/html"}
   :body (str "<span id=\"counter\">" @counter "</span>")})

(defn decrement-handler [_]
  (swap! counter dec)
  {:status 200
   :headers {"Content-Type" "text/html"}
   :body (str "<span id=\"counter\">" @counter "</span>")})

(defn reset-handler [_]
  (reset! counter 0)
  {:status 200
   :headers {"Content-Type" "text/html"}
   :body (str "<span id=\"counter\">" @counter "</span>")})

;; Main app: routes requests
(defn app [request]
  (case (:uri request)
    "/" (root-handler request)
    "/inc" (increment-handler request)
    "/dec" (decrement-handler request)
    "/reset" (reset-handler request)
    {:status 404
     :headers {"Content-Type" "text/plain"}
     :body "Not Found"}))

;; Start server
(defn -main [& args]
  (let [port (Integer. (or (first args) "3000"))]
    (println (str "Starting Datastar counter server on http://localhost:" port))
    (run-jetty (wrap-params app)
               {:port port
                :join? false})))