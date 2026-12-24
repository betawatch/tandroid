// default package

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vad implements OnSuccessListener, vd, bfd {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vad(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ko2 ko2Var = (ko2) this.a;
        l61 l61Var = (l61) this.b;
        zf4.b("wear-auth: /token delivered to " + ((String) ko2Var.e));
        l61Var.setLoading(false);
        xad.d = null;
        ry0 ry0Var = xad.c;
        if (ry0Var != null) {
            ry0Var.dismiss();
            xad.c = null;
        }
    }

    @Override // bfd
    public final Object run() {
        w wVar = (w) this.a;
        byte[] bArr = (byte[]) this.b;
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

    @Override // vd
    public final void u(de deVar, int i) {
        s11.r((Activity) this.a, Uri.parse((String) this.b), true, false);
    }
}
