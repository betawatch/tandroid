// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public zk(v28 v28Var) {
        k1i k1iVar = new k1i((byte) 19);
        g8h g8hVar = new g8h();
        this.c = k1iVar;
        this.b = new ArrayList();
        this.a = g8hVar;
        v28Var.a(new sh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            djg.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ zk(Object obj) {
        this.b = obj;
    }
}
