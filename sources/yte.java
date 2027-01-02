// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yte extends lgf {
    public String h;
    public byte n;
    public boolean r;
    public String s;
    public String[] e = new String[0];
    public gcf[] f = new gcf[0];
    public final xte w = new xte(this, 1);

    public static String[] k0(Context context, int i) {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = un3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        un3.d(linkedHashMap, i);
        un3.b(linkedHashMap);
        un3.e(linkedHashMap);
        if (context != null) {
            un3.c(linkedHashMap, context);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String i3 = LocalTranslate.i((String) obj);
            if (i3 != null && !arrayList.contains(i3)) {
                arrayList.add(i3);
            }
        }
        String[] strArr = xc6.a;
        for (int i4 = 0; i4 < 82; i4++) {
            String str = strArr[i4];
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String l0() {
        String i;
        String E0 = qaf.E0();
        String B0 = qaf.B0(qaf.H0(E0, null, null));
        if (!LocalTranslate.g() || (i = LocalTranslate.i(E0)) == null) {
            return B0;
        }
        if (xc6.x(i) != null) {
            B0 = xc6.w(xc6.v(i), i);
        }
        if (!xc6.d(xc6.u(i))) {
            long m = xc6.m(xc6.u(i));
            return m > 0 ? md6.a0(null, null, 2131748366, B0, pm.j0(m, false, false)) : B0;
        }
        long j = xc6.p(xc6.u(i))[1];
        return md6.a0(null, null, 2131748367, B0, Integer.valueOf(j > 0 ? Math.round((r0[0] * 100.0f) / j) : 0));
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        String[] k0 = k0(context, this.currentAccount);
        this.e = k0;
        this.f = new gcf[k0.length];
        int i = 0;
        while (true) {
            String[] strArr = this.e;
            if (i >= strArr.length) {
                m0(false);
                this.fragmentView = super.createView(context);
                this.a.z1();
                this.a.setSectionsDrawBackground(true);
                xc6.a(this.w);
                xc6.q();
                return this.fragmentView;
            }
            String str = strArr[i];
            gcf[] gcfVarArr = this.f;
            Context context2 = context;
            gcf gcfVar = new gcf(context2, str, xc6.s(str), true, false);
            gcfVarArr[i] = gcfVar;
            gcfVar.setChecked(true);
            gcfVar.f0 = new cu2(str, (byte) 9);
            gcfVar.setOnClickListener(new baa(gcfVar, (byte) 25));
            i++;
            context = context2;
        }
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        String format;
        boolean g = LocalTranslate.g();
        if (LocalTranslate.h()) {
            jgfVar.V();
            arrayList.add(zef.v(md6.M0(2131748391, null)));
            zef y = zef.y(1, md6.M0(2131744693, null));
            y.N(g);
            arrayList.add(y);
            zef y2 = zef.y(2, md6.M0(2131744697, null));
            y2.N(!g);
            arrayList.add(y2);
            jgfVar.U();
            arrayList.add(zef.E(md6.M0(2131748390, null)));
        }
        boolean equals = "disabled".equals((String) getMessagesController().r4.b3.g);
        boolean z = !"disabled".equals((String) getMessagesController().r4.c3.g) && (g || !getMessagesController().R3());
        if (!equals || z) {
            jgfVar.V();
        }
        if (!equals) {
            zef i = zef.i(4, md6.M0(2131744850, null));
            i.N(getMessagesController().o4.w());
            arrayList.add(i);
        }
        if (z) {
            zef i2 = zef.i(5, md6.M0(2131744849, null));
            i2.N(getMessagesController().o4.y());
            i2.u = (g || getUserConfig().p()) ? false : true;
            arrayList.add(i2);
        }
        if (!equals || z) {
            jgfVar.U();
            arrayList.add(zef.E(null));
        }
        jgfVar.V();
        String M0 = md6.M0(2131743304, null);
        String valueOf = String.valueOf(l0());
        this.s = valueOf;
        arrayList.add(zef.f(M0, valueOf, 3));
        if (getMessagesController().o4.w() || getMessagesController().o4.y()) {
            String M02 = md6.M0(2131751281, null);
            HashSet i0 = re9.i0();
            if (i0.isEmpty()) {
                format = "";
            } else if (i0.size() == 1) {
                format = qaf.B0(qaf.H0((String) i0.iterator().next(), new boolean[1], null));
            } else if (i0.size() <= 2) {
                StringBuilder sb = new StringBuilder();
                Iterator it = i0.iterator();
                while (it.hasNext()) {
                    String B0 = qaf.B0(qaf.H0((String) it.next(), new boolean[1], null));
                    if (B0 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(B0);
                    }
                }
                format = sb.toString();
            } else {
                format = String.format(md6.J0(i0.size(), "Languages"), Integer.valueOf(i0.size()));
            }
            arrayList.add(zef.f(M02, format, 6));
        }
        jgfVar.U();
        arrayList.add(zef.E(md6.M0(2131743305, null)));
        this.r = xc6.c();
        if (g) {
            jgfVar.V();
            arrayList.add(zef.u(7, md6.M0(2131748392, null)));
            int i3 = 0;
            while (true) {
                gcf[] gcfVarArr = this.f;
                if (i3 >= gcfVarArr.length) {
                    break;
                }
                gcfVarArr[i3].setDivider(i3 < gcfVarArr.length - 1 || this.r);
                arrayList.add(zef.j(i3 + 100, this.f[i3]));
                i3++;
            }
            if (this.r) {
                zef e = zef.e(8, md6.M0(2131748395, null));
                e.s = true;
                arrayList.add(e);
            }
            jgfVar.U();
            arrayList.add(zef.E(null));
        }
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131748686, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        int i = zefVar.d;
        int i2 = jq7.F1;
        switch (i) {
            case 1:
            case 2:
                boolean z = i == 1;
                if (z != LocalTranslate.g()) {
                    rd7.g1().edit().putBoolean("translate_on_device", z).apply();
                    xc6.n();
                    if (!z) {
                        LocalTranslate.j();
                    }
                    getMessagesController().o4.K();
                    break;
                } else {
                    return;
                }
            case 3:
                presentFragment(new icf(null));
                return;
            case 4:
                getMessagesController().o4.R(!getMessagesController().o4.w());
                jq7.f(this.currentAccount).k(i2, new Object[0]);
                break;
            case 5:
                boolean y = getMessagesController().o4.y();
                boolean z2 = !y;
                if (!y && !LocalTranslate.g() && !getUserConfig().p()) {
                    showDialog(new gn8((e) this, 13, false));
                    return;
                } else {
                    getMessagesController().o4.Q(z2);
                    jq7.f(this.currentAccount).k(i2, new Object[0]);
                    break;
                }
            case 6:
                presentFragment(new re9());
                return;
            case 7:
            default:
                return;
            case 8:
                String[] strArr = xc6.a;
                LocalTranslate.j();
                File[] listFiles = xc6.f().listFiles();
                if (listFiles != null) {
                    for (File file : listFiles) {
                        file.delete();
                    }
                }
                SharedPreferences.Editor edit = rd7.g1().edit();
                for (String str : rd7.g1().getAll().keySet()) {
                    if (str.startsWith("ltr_stamp_")) {
                        edit.remove(str);
                    }
                }
                edit.apply();
                xc6.n();
                sr2.u(null, 2131748394, d41.b0(this), R.raw.ic_delete, 36);
                for (gcf gcfVar : this.f) {
                    gcfVar.e();
                }
                break;
        }
        this.a.j3.O(true);
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0029, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0027, code lost:
    
        if (r0 == 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0() {
        int i;
        int J1;
        if (this.a == null || !isLastFragment()) {
            return;
        }
        if (this.h != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.e;
                if (i2 >= strArr.length) {
                    break;
                }
                if (strArr[i2].equals(this.h)) {
                    i = i2 + 100;
                    break;
                }
                i2++;
            }
        } else {
            i = this.n;
        }
        if (i == 0 || (J1 = this.a.J1(i)) < 0) {
            return;
        }
        this.h = null;
        this.n = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof h66;
        za zaVar = this.a;
        if (z) {
            ((h66) zaVar.getLayoutManager()).g1(J1, pm.M(120.0f));
        } else {
            zaVar.B0(J1);
        }
        pm.i3(new ff7((Object) this, i, (byte) 29), 200L);
    }

    public final void m0(boolean z) {
        HashSet hashSet = new HashSet();
        Iterator it = re9.i0().iterator();
        while (it.hasNext()) {
            String i = LocalTranslate.i((String) it.next());
            if (i != null) {
                hashSet.add(i);
            }
        }
        for (int i2 = 0; i2 < this.f.length; i2++) {
            String[] strArr = this.e;
            if (i2 >= strArr.length) {
                return;
            }
            float f = hashSet.contains(strArr[i2]) ? 0.65f : 1.0f;
            gcf[] gcfVarArr = this.f;
            if (z) {
                gcfVarArr[i2].animate().alpha(f).setDuration(220L).start();
            } else {
                gcfVarArr[i2].setAlpha(f);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        xc6.m.remove(this.w);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        jgf jgfVar;
        super.onResume();
        za zaVar = this.a;
        byte b = 0;
        if (zaVar != null && (jgfVar = zaVar.j3) != null) {
            jgfVar.O(false);
        }
        m0(true);
        pm.i3(new xte(this, b), 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            j0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
