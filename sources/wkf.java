// default package

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wkf implements re, OnSuccessListener, b2g {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wkf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        vn2 vn2Var = (vn2) this.b;
        w61 w61Var = (w61) this.c;
        ug4.b("wear-auth: /token delivered to " + ((String) vn2Var.e));
        w61Var.setLoading(false);
        zxf.d = null;
        dz0 dz0Var = zxf.c;
        if (dz0Var != null) {
            dz0Var.dismiss();
            zxf.c = null;
        }
    }

    @Override // b2g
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
                jlf jlfVar = (jlf) obj2;
                ((boolean[]) obj)[0] = true;
                jlfVar.s0 = 17;
                Intent intent = new Intent(jlfVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", jlfVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", jlfVar.a);
                try {
                    jlfVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    ug4.g(th, true);
                    return;
                }
            case 1:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                break;
            case 2:
                zeVar.dismiss();
                euf eufVar = new euf();
                eufVar.r = !((Boolean) obj).booleanValue();
                ((luf) obj2).presentFragment(eufVar);
                break;
            case 3:
                ((lkf) obj2).run();
                ((dz0) obj).dismiss();
                break;
            case 4:
                c cVar = (c) obj;
                e21 h = zeVar.h(i, true, true);
                h.d();
                iuf iufVar = new iuf((luf) obj2, h, b2);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new sb1((Object) cVar, (Object) new ca5(cVar, iufVar, (byte) 1), true, false, (byte) 3));
                break;
            default:
                f21.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }
}
