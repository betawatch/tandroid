// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLEnumObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz2 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ wz2 I;
    public final /* synthetic */ ny0 J;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ er6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ e61 e;
    public final /* synthetic */ qu3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ qu2 n;
    public final /* synthetic */ mse r;
    public final /* synthetic */ ave s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ xz2(boolean[] zArr, int[] iArr, er6 er6Var, String[] strArr, e61 e61Var, qu3 qu3Var, TreeSet treeSet, qu2 qu2Var, mse mseVar, ave aveVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, wz2 wz2Var, ny0 ny0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = er6Var;
        this.d = strArr;
        this.e = e61Var;
        this.f = qu3Var;
        this.h = treeSet;
        this.n = qu2Var;
        this.r = mseVar;
        this.s = aveVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = wz2Var;
        this.J = ny0Var;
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
        final e61 e61Var = this.e;
        e61Var.setLoading(false);
        e61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder t = vd4.t(charSequence);
        boolean a = brh.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        t.append((a || brh.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = t.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final qu2 qu2Var = this.n;
        if (isEmpty) {
            qu2Var.run();
            return;
        }
        int length = sb.length();
        final mse mseVar = this.r;
        final ave aveVar = this.s;
        if (length < 4 || sb.length() > 32) {
            mseVar.setText(md6.M0(sb.length() < 4 ? 2131743005 : 2131743006, null));
            fwe.X(mseVar.getTextView(), eve.k7, aveVar);
            return;
        }
        mseVar.setText(md6.M0(2131743017, null));
        fwe.X(mseVar.getTextView(), eve.v6, aveVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.H;
        final wz2 wz2Var = this.I;
        final ny0 ny0Var = this.J;
        Runnable runnable = new Runnable() { // from class: sz2
            @Override // java.lang.Runnable
            public final void run() {
                runnableArr[0] = null;
                final boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                final int[] iArr3 = iArr;
                int i3 = iArr3[0];
                final int i4 = i;
                if (i4 == i3) {
                    i1e i1eVar = new i1e();
                    final String str = sb;
                    i1eVar.username = str;
                    final int i5 = i2;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    mc mcVar = new mc((byte) 0);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final e61 e61Var2 = e61Var;
                    final qu2 qu2Var2 = qu2Var;
                    final TreeSet treeSet2 = treeSet;
                    final wz2 wz2Var2 = wz2Var;
                    final ave aveVar2 = aveVar;
                    final mse mseVar2 = mseVar;
                    final ny0 ny0Var2 = ny0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(i1eVar, mcVar, new qjf() { // from class: uz2
                        @Override // qjf
                        public final void a(Object obj, Object obj2) {
                            TLEnumObject tLEnumObject = (TLEnumObject) obj;
                            bvb bvbVar = (bvb) obj2;
                            if (zArr2[0]) {
                                return;
                            }
                            if (i4 == iArr3[0]) {
                                iArr4[0] = -1;
                                boolean b = dja.b(xfb.b, tLEnumObject);
                                String str2 = str;
                                e61 e61Var3 = e61Var2;
                                if (b) {
                                    strArr2[0] = str2;
                                    e61Var3.setEnabled(true);
                                    qu2Var2.run();
                                    return;
                                }
                                String str3 = bvbVar == null ? "USERNAME_OCCUPIED" : bvbVar.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                wz2 wz2Var3 = wz2Var2;
                                ave aveVar3 = aveVar2;
                                CharSequence d = brh.d(i6, str2, treeSet3, str3, wz2Var3, aveVar3);
                                CharSequence M0 = d != null ? d : md6.M0(2131751650, null);
                                mse mseVar3 = mseVar2;
                                mseVar3.setText(M0);
                                fwe.X(mseVar3.getTextView(), eve.k7, aveVar3);
                                if (d != null || bvbVar == null) {
                                    return;
                                }
                                e61Var3.setEnabled(true);
                                qm8.v(ny0Var2.H, aveVar3, bvbVar, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        pm.i3(runnable, 300L);
    }
}
