// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w23 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ v23 F;
    public final /* synthetic */ vy0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ av6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ l61 e;
    public final /* synthetic */ lw3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ nx2 n;
    public final /* synthetic */ wtb r;
    public final /* synthetic */ iwb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ w23(boolean[] zArr, int[] iArr, av6 av6Var, String[] strArr, l61 l61Var, lw3 lw3Var, TreeSet treeSet, nx2 nx2Var, wtb wtbVar, iwb iwbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, v23 v23Var, vy0 vy0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = av6Var;
        this.d = strArr;
        this.e = l61Var;
        this.f = lw3Var;
        this.h = treeSet;
        this.n = nx2Var;
        this.r = wtbVar;
        this.s = iwbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = v23Var;
        this.G = vy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final boolean[] zArr = this.a;
        if (zArr[0] || this.b[0] >= 0) {
            return;
        }
        this.c.run();
        final String[] strArr = this.d;
        strArr[0] = null;
        final l61 l61Var = this.e;
        l61Var.setLoading(false);
        l61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder r = bh4.r(charSequence);
        boolean a = a33.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        r.append((a || a33.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = r.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final nx2 nx2Var = this.n;
        if (isEmpty) {
            nx2Var.run();
            return;
        }
        int length = sb.length();
        final wtb wtbVar = this.r;
        final iwb iwbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            wtbVar.setText(kh6.M0(sb.length() < 4 ? 2131743242 : 2131743243, null));
            lxb.X(wtbVar.getTextView(), nwb.q7, iwbVar);
            return;
        }
        wtbVar.setText(kh6.M0(2131743254, null));
        lxb.X(wtbVar.getTextView(), nwb.B6, iwbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final v23 v23Var = this.F;
        final vy0 vy0Var = this.G;
        Runnable runnable = new Runnable() { // from class: r23
            @Override // java.lang.Runnable
            public final void run() {
                byte b = 0;
                runnableArr[0] = null;
                final boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                final int[] iArr3 = iArr;
                int i3 = iArr3[0];
                final int i4 = i;
                if (i4 == i3) {
                    TL_bots.checkUsername checkusername = new TL_bots.checkUsername();
                    final String str = sb;
                    checkusername.username = str;
                    final int i5 = i2;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    tc tcVar = new tc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final l61 l61Var2 = l61Var;
                    final nx2 nx2Var2 = nx2Var;
                    final TreeSet treeSet2 = treeSet;
                    final v23 v23Var2 = v23Var;
                    final iwb iwbVar2 = iwbVar;
                    final wtb wtbVar2 = wtbVar;
                    final vy0 vy0Var2 = vy0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, tcVar, new zkc() { // from class: t23
                        @Override // zkc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.Bool bool = (TLRPC.Bool) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            if (zArr2[0]) {
                                return;
                            }
                            if (i4 == iArr3[0]) {
                                iArr4[0] = -1;
                                boolean z = bool instanceof TLRPC.TL_boolTrue;
                                String str2 = str;
                                l61 l61Var3 = l61Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    l61Var3.setEnabled(true);
                                    nx2Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                v23 v23Var3 = v23Var2;
                                iwb iwbVar3 = iwbVar2;
                                CharSequence d = a33.d(i6, str2, treeSet3, str3, v23Var3, iwbVar3);
                                CharSequence M0 = d != null ? d : kh6.M0(2131751685, null);
                                wtb wtbVar3 = wtbVar2;
                                wtbVar3.setText(M0);
                                lxb.X(wtbVar3.getTextView(), nwb.q7, iwbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                l61Var3.setEnabled(true);
                                js8.u(vy0Var2.E, iwbVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        bm.g3(runnable, 300L);
    }
}
