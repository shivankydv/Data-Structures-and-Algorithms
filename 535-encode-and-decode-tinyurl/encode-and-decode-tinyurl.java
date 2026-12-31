class Codec {
    private final Map<Integer, String> map = new HashMap<>();
    private int id = 0;
    public String encode(String longUrl) {
        map.put(id, longUrl);
        return "https://tinyurl.com/" + id++;
    }
    public String decode(String shortUrl) {
        String key = shortUrl.substring(shortUrl.lastIndexOf("/") + 1);
        int mapId = Integer.parseInt(key);
        return map.get(mapId);
    }
}