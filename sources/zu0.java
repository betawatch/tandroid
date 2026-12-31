// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements te {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zu0(long j, yjf yjfVar, int i, long j2, az7 az7Var) {
        this.b = j;
        this.e = yjfVar;
        this.c = i;
        this.d = j2;
        this.f = az7Var;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                wu0 wu0Var = (wu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    t1e t1eVar = new t1e();
                    t1eVar.enabled = false;
                    int i2 = this.c;
                    t1eVar.bot = gg7.w1(i2).s1(this.b);
                    t1eVar.peer = gg7.w1(i2).n1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(t1eVar, new ym(zArr, wu0Var, (byte) 7));
                    break;
                }
                break;
            default:
                final yjf yjfVar = (yjf) obj2;
                final az7 az7Var = (az7) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    def defVar = new def() { // from class: o65
                        @Override // def
                        public final void f(t0c t0cVar) {
                            yjf yjfVar2 = yjfVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            t00 t00Var = new t00(yjfVar2, i4, j3, eVar, az7Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = q65.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            q65.b(eVar, j, t0cVar, twoStepVerificationActivity, null, t00Var);
                        }
                    };
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = defVar;
                    twoStepVerificationActivity.E0(new i65(T, twoStepVerificationActivity, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zu0(boolean[] zArr, int i, long j, long j2, wu0 wu0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = wu0Var;
    }
}
