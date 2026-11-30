// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z03 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ zd F;
    public final /* synthetic */ nx0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ nr6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ d51 e;
    public final /* synthetic */ nu3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ nv2 n;
    public final /* synthetic */ fpb r;
    public final /* synthetic */ trb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ z03(boolean[] zArr, int[] iArr, nr6 nr6Var, String[] strArr, d51 d51Var, nu3 nu3Var, TreeSet treeSet, nv2 nv2Var, fpb fpbVar, trb trbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, zd zdVar, nx0 nx0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = nr6Var;
        this.d = strArr;
        this.e = d51Var;
        this.f = nu3Var;
        this.h = treeSet;
        this.n = nv2Var;
        this.r = fpbVar;
        this.s = trbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = zdVar;
        this.G = nx0Var;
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
        final d51 d51Var = this.e;
        d51Var.setLoading(false);
        d51Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder s = se4.s(charSequence);
        boolean a = d13.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        s.append((a || d13.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = s.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final nv2 nv2Var = this.n;
        if (isEmpty) {
            nv2Var.run();
            return;
        }
        int length = sb.length();
        final fpb fpbVar = this.r;
        final trb trbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            fpbVar.setText(xd6.M0(sb.length() < 4 ? 2131743301 : 2131743302, null));
            vsb.X(fpbVar.getTextView(), xrb.q7, trbVar);
            return;
        }
        fpbVar.setText(xd6.M0(2131743313, null));
        vsb.X(fpbVar.getTextView(), xrb.B6, trbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final zd zdVar = this.F;
        final nx0 nx0Var = this.G;
        Runnable runnable = new Runnable() { // from class: v03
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
                    ic icVar = new ic(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final d51 d51Var2 = d51Var;
                    final nv2 nv2Var2 = nv2Var;
                    final TreeSet treeSet2 = treeSet;
                    final zd zdVar2 = zdVar;
                    final trb trbVar2 = trbVar;
                    final fpb fpbVar2 = fpbVar;
                    final nx0 nx0Var2 = nx0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, icVar, new ggc() { // from class: x03
                        @Override // ggc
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
                                d51 d51Var3 = d51Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    d51Var3.setEnabled(true);
                                    nv2Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                zd zdVar3 = zdVar2;
                                trb trbVar3 = trbVar2;
                                CharSequence d = d13.d(i6, str2, treeSet3, str3, zdVar3, trbVar3);
                                CharSequence M0 = d != null ? d : xd6.M0(2131751684, null);
                                fpb fpbVar3 = fpbVar2;
                                fpbVar3.setText(M0);
                                vsb.X(fpbVar3.getTextView(), xrb.q7, trbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                d51Var3.setEnabled(true);
                                tn8.u(nx0Var2.F, trbVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        hl.e3(runnable, 300L);
    }
}
