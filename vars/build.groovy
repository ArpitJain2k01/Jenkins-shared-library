def call(String imageName, String tag) {
    echo "Building Docker image: ${imageName}:${tag}"

    withEnv(["IMAGE_NAME=${imageName}", "IMAGE_TAG=${tag}"]) {
        sh '''
            docker build -t "${IMAGE_NAME}:${IMAGE_TAG}" .
        '''
    }
}
