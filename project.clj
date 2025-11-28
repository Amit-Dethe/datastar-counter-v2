(defproject datastar-counter-v2 "0.1.0"
  :description "Datastar counter with inc/dec/reset"
  :dependencies [[org.clojure/clojure "1.11.1"]
                 [ring "1.9.6"]
                 [ring/ring-jetty-adapter "1.9.6"]]
  :main counter.core
  :aot :all)