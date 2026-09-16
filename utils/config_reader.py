class ConfigReader:

    @staticmethod
    def read_config():
        config = {}
        with open("resources/config/config.properties", "r") as file:

            for line in file:
                line = line.strip()
                if line and not line.startswith("#"):
                    key, value = line.split("=", 1)
                    config[key.strip()] = value.strip()
        return config

    @staticmethod
    def get_base_url():
        config = ConfigReader.read_config()
        environment = config["environment"]
        return config[f"{environment}.url"]