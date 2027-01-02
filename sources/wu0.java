// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu0 implements te {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wu0(long j, xjf xjfVar, int i, long j2, jw7 jw7Var) {
        this.b = j;
        this.e = xjfVar;
        this.c = i;
        this.d = j2;
        this.f = jw7Var;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                tu0 tu0Var = (tu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    y1e y1eVar = new y1e();
                    y1eVar.enabled = false;
                    int i2 = this.c;
                    y1eVar.bot = rd7.w1(i2).s1(this.b);
                    y1eVar.peer = rd7.w1(i2).n1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(y1eVar, new ym(zArr, tu0Var, (byte) 7));
                    break;
                }
                break;
            default:
                final xjf xjfVar = (xjf) obj2;
                final jw7 jw7Var = (jw7) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    cef cefVar = new cef() { // from class: s45
                        @Override // cef
                        public final void e(yyb yybVar) {
                            xjf xjfVar2 = xjfVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            s00 s00Var = new s00(xjfVar2, i4, j3, eVar, jw7Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = u45.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            u45.b(eVar, j, yybVar, twoStepVerificationActivity, null, s00Var);
                        }
                    };
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = cefVar;
                    twoStepVerificationActivity.F0(new m45(T, twoStepVerificationActivity, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wu0(boolean[] zArr, int i, long j, long j2, tu0 tu0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = tu0Var;
    }
}
