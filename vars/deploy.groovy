def call(){
  echo 'Running the container'
  sh '''
      docker compose up -d
      docker logout
  '''
}
