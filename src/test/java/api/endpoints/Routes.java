package api.endpoints;

public class Routes {
    public static String base_url ="https://petstore.swagger.io/v2";

    public static String post_url = base_url + "/user";
    public static String get_url = base_url + "/user/{username}";
    public static String update_url = base_url + "/user/{username}";
    public static String delete_url = base_url + "/user/{username}";

    //store module
    public static String store_post_url = base_url + "/store/order";
    public static String store_get_url = base_url + "/store/order/{orderid}";
    public static String store_delete_url = base_url + "/store/order/{orderid}";
    public static String store_inventory_url = base_url + "/store/inventory";

    //pet module
    public static String pet_post_url = base_url + "/pet";
    public static String pet_update_url = base_url + "/pet";
    public static String pet_get_url = base_url + "/pet/{petid}";
    public static String pet_delete_url = base_url + "/pet/{petid}";
    public static String pet_find_status_url = base_url + "/pet/findByStatus";




}
