// default package

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vhf implements re, OnSuccessListener, hyf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vhf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        un2 un2Var = (un2) this.b;
        v61 v61Var = (v61) this.c;
        tg4.b("wear-auth: /token delivered to " + ((String) un2Var.e));
        v61Var.setLoading(false);
        cuf.d = null;
        dz0 dz0Var = cuf.c;
        if (dz0Var != null) {
            dz0Var.dismiss();
            cuf.c = null;
        }
    }

    @Override // hyf
    public final Object run() {
        w wVar = (w) this.b;
        byte[] bArr = (byte[]) this.c;
        synchronized (wVar) {
            if (bArr != null) {
                if (wVar.d.size() + bArr.length <= 16777216) {
                    wVar.d.write(bArr, 0, bArr.length);
                }
            }
            wVar.d.reset();
            throw new IllegalStateException("Widget engine: argument too large");
        }
        return null;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj2;
                Intent intent = new Intent(activity, (Class<?>) LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent);
                break;
            case 1:
                zeVar.dismiss();
                lqf lqfVar = new lqf();
                lqfVar.r = !((Boolean) obj).booleanValue();
                ((sqf) obj2).presentFragment(lqfVar);
                break;
            case 2:
                ((qkf) obj2).run();
                ((dz0) obj).dismiss();
                break;
            case 3:
                c cVar = (c) obj;
                d21 h = zeVar.h(i, true, true);
                h.d();
                pqf pqfVar = new pqf((sqf) obj2, h, b2);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new rb1((Object) cVar, (Object) new aa5(cVar, pqfVar, (byte) 2), true, false, (byte) 3));
                break;
            default:
                e21.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }
}
