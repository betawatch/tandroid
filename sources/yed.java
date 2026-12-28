// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class yed extends TLObject {
    public long bot_id;
    public boolean can_save_credentials;
    public String description;
    public long form_id;
    public u9c invoice;
    public vxb native_params;
    public String native_provider;
    public boolean password_missing;
    public f2d photo;
    public long provider_id;
    public aic saved_info;
    public String title;
    public String url;
    public ArrayList<zhc> additional_methods = new ArrayList<>();
    public ArrayList<bic> saved_credentials = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();
}
