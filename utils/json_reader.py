import json


class JsonReader:

    @staticmethod
    def read_json(path):
        with open(path, "r") as file:
            return json.load(file)