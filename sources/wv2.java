// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wv2 implements OnSuccessListener, OnFailureListener, lhb {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wv2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [lp3] */
    /* JADX WARN: Type inference failed for: r6v0, types: [lp3] */
    @Override // lhb
    public final void a(khb khbVar, boolean z) {
        String str;
        shb shbVar = (shb) this.d;
        String[] strArr = new String[1];
        int i = this.a;
        String str2 = null;
        String str3 = null;
        str2 = null;
        str2 = null;
        if (!z && khbVar != null && khbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                str3 = DictationAsr.t(khbVar.a, strArr);
            } catch (Throwable th) {
                bg4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder l = ps9.l(i, "Dictation: captions: chunk ", " heard in ");
            l.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            l.append(" ms (decoded in ");
            l.append(elapsedRealtime - this.b);
            l.append(" ms): ");
            if (str3 != null) {
                str = str3;
            } else {
                str = strArr[0];
                if (str == null) {
                    str = "no verdict";
                }
            }
            l.append((Object) str);
            bg4.b(l.toString());
            str2 = str3;
        }
        bm.f3(new jg7(shbVar, i, z, this.c, (lp3) str2, khbVar, strArr));
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$26(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$25(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public /* synthetic */ wv2(shb shbVar, int i, long j, int i2) {
        this.d = shbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
