// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ z77 c;

    public /* synthetic */ ym1(wu1 wu1Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tcd tcdVar;
        int i;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        wu1 wu1Var = this.b;
        z77 z77Var = this.c;
        switch (b) {
            case 0:
                z77 z77Var2 = this.c;
                mfc mfcVar = z77Var2.k.media;
                if (mfcVar != null && (tcdVar = mfcVar.webpage) != null && tcdVar.cached_page != null) {
                    tz1 tz1Var = wu1Var.g4;
                    if (tz1Var != null) {
                        String str = tcdVar.url;
                        bd4 bd4Var = tz1Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(bd4Var.a) || uptimeMillis - bd4Var.b >= 1000) {
                            bd4Var.a = str;
                            bd4Var.b = uptimeMillis;
                            tz1Var.a(z77Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(z77Var2) == null) {
                        wu1Var.createArticleViewer(false).L(z77Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                wu1 wu1Var2 = this.b;
                wu1Var2.getClass();
                wu1Var2.Eb(z77Var.j1(), 0, true, 0, true, 0, null, null, new zn1(wu1Var2, b2));
                if (wu1Var2.E6.isEmpty()) {
                    wu1Var2.Ec(false);
                    break;
                }
                break;
            case 2:
                wu1Var.getMessagesController().Q3(wu1Var.e, wu1Var.f, z77Var.j1(), true, false, false);
                wu1Var.T3 = null;
                break;
            case 3:
                if (!z77.Z4(z77Var.k)) {
                    MediaController.x().Q(z77Var);
                    break;
                } else {
                    wu1Var.Ha(null, z77Var);
                    break;
                }
            case 4:
                int S1 = z77Var.S1();
                fac facVar = z77Var.k;
                int i2 = facVar.id;
                long E0 = z77.E0(facVar);
                wu1 wu1Var3 = this.b;
                wu1Var3.Eb(S1, i2, true, E0 == wu1Var3.i7 ? 1 : 0, false, 0, null, ((tcc) z77Var.k.action).answer.option, null);
                break;
            case 5:
                int S12 = z77Var.S1();
                fac facVar2 = z77Var.k;
                int i3 = facVar2.id;
                long E02 = z77.E0(facVar2);
                wu1 wu1Var4 = this.b;
                wu1Var4.Eb(S12, i3, true, E02 == wu1Var4.i7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 6:
                int S13 = z77Var.S1();
                fac facVar3 = z77Var.k;
                int i4 = facVar3.id;
                long E03 = z77.E0(facVar3);
                wu1 wu1Var5 = this.b;
                wu1Var5.k(S13, i4, true, E03 == wu1Var5.i7 ? 1 : 0, false, 0);
                break;
            case 7:
                fac facVar4 = z77Var.k;
                int i5 = facVar4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                facVar4.destroyTime = wu1Var.getConnectionsManager().getCurrentTime() + i;
                z77Var.k.destroyTimeMillis = wu1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (wu1Var.h == null) {
                    wu1Var.getMessagesController().B3(wu1Var.q6, z77Var.j1(), null, i, 0L, z);
                    break;
                } else {
                    wu1Var.getMessagesController().A3(wu1Var.q6, i, z77Var.k.random_id);
                    break;
                }
            default:
                j41.b0(wu1Var).c(rf6.M0(2131754481, null)).j();
                wu1Var.lb(z77Var);
                wu1Var.nb(z77Var);
                break;
        }
    }
}
