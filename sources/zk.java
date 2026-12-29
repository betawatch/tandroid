// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public zk(m48 m48Var) {
        d5i d5iVar = new d5i((byte) 19);
        ach achVar = new ach();
        this.c = d5iVar;
        this.b = new ArrayList();
        this.a = achVar;
        m48Var.a(new sh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            xmg.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ zk(Object obj) {
        this.b = obj;
    }
}
