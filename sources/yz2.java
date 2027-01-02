// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz2 implements Runnable {
    public final /* synthetic */ boolean[] H;
    public final /* synthetic */ xjf I;
    public final /* synthetic */ ny0 J;
    public final /* synthetic */ wz2 K;
    public final /* synthetic */ ave L;
    public final /* synthetic */ mse M;
    public final /* synthetic */ Context N;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ qu3 c;
    public final /* synthetic */ TreeSet d;
    public final /* synthetic */ String[] e;
    public final /* synthetic */ xz2 f;
    public final /* synthetic */ qu3 h;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ er6 r;
    public final /* synthetic */ e61 s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ w8d y;

    public /* synthetic */ yz2(boolean[] zArr, int[] iArr, qu3 qu3Var, TreeSet treeSet, String[] strArr, xz2 xz2Var, qu3 qu3Var2, int[] iArr2, er6 er6Var, e61 e61Var, boolean z, int i, w8d w8dVar, boolean[] zArr2, xjf xjfVar, ny0 ny0Var, wz2 wz2Var, ave aveVar, mse mseVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = qu3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = xz2Var;
        this.h = qu3Var2;
        this.n = iArr2;
        this.r = er6Var;
        this.s = e61Var;
        this.w = z;
        this.x = i;
        this.y = w8dVar;
        this.H = zArr2;
        this.I = xjfVar;
        this.J = ny0Var;
        this.K = wz2Var;
        this.L = aveVar;
        this.M = mseVar;
        this.N = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final qu3 qu3Var = this.h;
        pu3 pu3Var = qu3Var.d;
        final boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        final int[] iArr = this.b;
        if (iArr[0] < 0) {
            final qu3 qu3Var2 = this.c;
            String charSequence = qu3Var2.getText().toString();
            StringBuilder t = vd4.t(charSequence);
            boolean a = brh.a(charSequence, "bot");
            final TreeSet treeSet = this.d;
            t.append((a || brh.c(charSequence, treeSet) != null) ? "" : "bot");
            String sb = t.toString();
            final String[] strArr = this.e;
            if (!TextUtils.equals(strArr[0], sb)) {
                this.f.run();
                return;
            }
            String trim = pu3Var.getText().toString().trim();
            boolean isEmpty = TextUtils.isEmpty(trim);
            final int[] iArr2 = this.n;
            if (isEmpty) {
                int i = -iArr2[0];
                iArr2[0] = i;
                pm.F3(i, qu3Var, null);
                return;
            }
            this.r.run();
            final e61 e61Var = this.s;
            e61Var.setLoading(true);
            e61Var.setEnabled(false);
            pu3Var.setEnabled(false);
            qu3Var2.d.setEnabled(false);
            final j1e j1eVar = new j1e();
            j1eVar.via_deeplink = this.w;
            j1eVar.username = strArr[0];
            j1eVar.name = trim;
            final int i2 = this.x;
            rd7 w1 = rd7.w1(i2);
            final w8d w8dVar = this.y;
            j1eVar.manager_id = w1.u1(w8dVar);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
            mc mcVar = new mc((byte) 0);
            final boolean[] zArr2 = this.H;
            final xjf xjfVar = this.I;
            final ny0 ny0Var = this.J;
            final wz2 wz2Var = this.K;
            final ave aveVar = this.L;
            final mse mseVar = this.M;
            final Context context = this.N;
            iArr[0] = connectionsManager.sendRequestTyped(j1eVar, mcVar, new qjf() { // from class: tz2
                @Override // qjf
                public final void a(Object obj, Object obj2) {
                    String r;
                    w8d w8dVar2 = (w8d) obj;
                    bvb bvbVar = (bvb) obj2;
                    if (zArr[0]) {
                        return;
                    }
                    iArr[0] = -1;
                    e61 e61Var2 = e61Var;
                    e61Var2.setLoading(false);
                    e61Var2.setEnabled(true);
                    qu3Var.d.setEnabled(true);
                    qu3Var2.d.setEnabled(true);
                    int i3 = i2;
                    ny0 ny0Var2 = ny0Var;
                    if (w8dVar2 != null) {
                        zArr2[0] = true;
                        rd7.w1(i3).n4(w8dVar2, false, false);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(w8dVar2);
                        hg7.c0(i3).s1(arrayList, null, false, false);
                        xjfVar.a(w8dVar2);
                        ny0Var2.dismiss();
                        return;
                    }
                    if (bvbVar != null) {
                        String str = j1eVar.username;
                        String str2 = bvbVar.text;
                        TreeSet treeSet2 = treeSet;
                        wz2 wz2Var2 = wz2Var;
                        ave aveVar2 = aveVar;
                        CharSequence d = brh.d(i3, str, treeSet2, str2, wz2Var2, aveVar2);
                        if (d != null) {
                            strArr[0] = null;
                            e61Var2.setEnabled(false);
                            mse mseVar2 = mseVar;
                            mseVar2.setText(d);
                            fwe.X(mseVar2.getTextView(), eve.k7, aveVar2);
                            int[] iArr3 = iArr2;
                            int i4 = -iArr3[0];
                            iArr3[0] = i4;
                            pm.F3(i4, mseVar2, null);
                        } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(bvbVar.text)) {
                            us usVar = rd7.w1(i3).r4;
                            boolean p = yhf.h(i3).p();
                            d41 d41Var = new d41(ny0Var2.H, aveVar2);
                            String M0 = md6.M0(2131751658, null);
                            SpannableStringBuilder P2 = pm.P2(p ? md6.a0(null, null, 2131751661, Integer.valueOf(usVar.e0.f())) : md6.a0(null, null, 2131751660, Integer.valueOf(usVar.e0.f()), Integer.valueOf(usVar.d0.f())), eve.u0(eve.pj, aveVar2), new ay0(ny0Var2, (byte) 3));
                            mu2 mu2Var = new mu2(ny0Var2, context, (byte) 8);
                            int t2 = pm.t(P2, "@BotFather");
                            if (t2 >= 0) {
                                P2.setSpan(new q1((Object) aveVar2, (Runnable) mu2Var, (byte) 6), t2, t2 + 10, 33);
                            }
                            w31 I = d41Var.I(R.raw.error, M0, P2);
                            I.j = 8000;
                            I.j();
                        } else {
                            String str3 = bvbVar.text;
                            if (str3 != null && str3.startsWith("FLOOD_WAIT_")) {
                                new d41(ny0Var2.H, aveVar2).I(R.raw.error, md6.M0(2131751658, null), md6.a0(null, null, 2131751659, md6.z(Integer.parseInt(bvbVar.text.substring(11))))).j();
                            } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(bvbVar.text)) {
                                w8d w8dVar3 = w8dVar;
                                if (TextUtils.isEmpty(hif.p(w8dVar3))) {
                                    r = hif.r(w8dVar3);
                                } else {
                                    r = "@" + hif.p(w8dVar3);
                                }
                                new d41(ny0Var2.H, aveVar2).Q(R.raw.error, 36, pm.Q2(eve.u0(eve.pj, aveVar2), md6.a0(null, null, 2131751653, r))).j();
                            } else {
                                qm8.v(ny0Var2.H, aveVar2, bvbVar, false);
                            }
                        }
                        pm.x1(ny0Var2.getCurrentFocus());
                    }
                }
            }, 1024);
        }
    }
}
