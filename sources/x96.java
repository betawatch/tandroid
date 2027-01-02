// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x96 extends e {
    public FrameLayout a;
    public a89 b;
    public h66 c;
    public d83 d;
    public w31 e;
    public int f;
    public final ik3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public x96() {
        super(null);
        this.h = new ik3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131746599, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 4));
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new FrameLayout(context);
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        a89 a89Var2 = this.b;
        h66 h66Var = new h66();
        this.c = h66Var;
        a89Var2.setLayoutManager(h66Var);
        a89 a89Var3 = this.b;
        d83 d83Var = new d83(this, (byte) 5);
        this.d = d83Var;
        a89Var3.setAdapter(d83Var);
        this.b.setSectionsDrawBackground(true);
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        wb3Var.m = false;
        this.b.setItemAnimator(wb3Var);
        this.a.addView(this.b, f2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new l36(this, (byte) 1));
        this.fragmentView = this.a;
        this.f = pm.S1() ? 360864 : 360928;
        i0();
        return this.fragmentView;
    }

    public final int e0(int i) {
        if (i == 3) {
            return 0;
        }
        if (i == 28700) {
            return 1;
        }
        return i == this.f ? 2 : -1;
    }

    public final void g0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (((r96) arrayList.get(i2)).e == i) {
                this.b.k1(new ri((Object) this, i2, (byte) 11));
                return;
            }
            i2++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(int i) {
        int e0 = e0(i);
        if (e0 == -1) {
            return;
        }
        this.n[e0] = true;
        j0();
        i0();
    }

    public final void i0() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new r96(1, 0, 0, 0, null));
        arrayList2.add(new r96(2, 0, 0, 0, a3i.c() <= 0 ? md6.M0(2131748507, null) : a3i.c() >= 100 ? md6.M0(2131748506, null) : md6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(a3i.c())))));
        arrayList2.add(new r96(0, 0, 0, 0, md6.M0(2131748484, null)));
        arrayList2.add(r96.c(R.drawable.msg2_sticker, 3, md6.M0(2131748486, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(r96.b(1, md6.M0(2131748498, null)));
            arrayList2.add(r96.b(2, md6.M0(2131748500, null)));
        }
        arrayList2.add(r96.c(R.drawable.msg2_smile_status, 28700, md6.M0(2131748491, null)));
        if (zArr[1]) {
            arrayList2.add(r96.b(16388, md6.M0(2131748498, null)));
            arrayList2.add(r96.b(8200, md6.M0(2131748497, null)));
            arrayList2.add(r96.b(4112, md6.M0(2131748500, null)));
        }
        arrayList2.add(r96.c(R.drawable.msg2_ask_question, this.f, md6.M0(2131748492, null)));
        if (zArr[2]) {
            arrayList2.add(r96.b(32, md6.N0("LiteOptionsBackground")));
            if (!pm.S1()) {
                arrayList2.add(r96.b(64, md6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(r96.b(128, md6.N0("LiteOptionsSpoiler")));
            if (yda.e()) {
                arrayList2.add(r96.b(256, md6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (yda.o() < 1) {
                    boolean z = i21.a;
                } else {
                    arrayList2.add(r96.b(262144, md6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(r96.b(32768, md6.N0("LiteOptionsScale")));
            if (nue.c()) {
                arrayList2.add(r96.b(65536, md6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(r96.c(R.drawable.msg2_call_earpiece, 512, md6.M0(2131748493, null)));
        arrayList2.add(r96.c(R.drawable.msg2_videocall, 1024, md6.M0(2131748496, null)));
        arrayList2.add(r96.c(R.drawable.msg2_gif, 2048, md6.M0(2131748499, null)));
        arrayList2.add(r96.c(R.drawable.photo_star, 131072, md6.M0(2131748489, null)));
        arrayList2.add(new r96(2, 0, 0, 0, ""));
        arrayList2.add(new r96(5, 0, 0, 1, md6.M0(2131748482, null)));
        arrayList2.add(new r96(2, 0, 0, 0, md6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.b != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt != null) {
                    this.b.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= 0) {
                        ArrayList arrayList = this.s;
                        if (U < arrayList.size()) {
                            r96 r96Var = (r96) arrayList.get(U);
                            int i2 = r96Var.a;
                            if (i2 == 3 || i2 == 4) {
                                w96 w96Var = (w96) childAt;
                                ImageView imageView = w96Var.e;
                                x96 x96Var = w96Var.H;
                                int i3 = r96Var.e;
                                if (i2 == 3) {
                                    boolean z = Integer.bitCount(i3) > 1;
                                    w96Var.w = z;
                                    if (z) {
                                        w96Var.c(r96Var, true);
                                        int e0 = x96Var.e0(i3);
                                        imageView.clearAnimation();
                                        qm8.u(imageView.animate().rotation((e0 < 0 || !x96Var.n[e0]) ? 0.0f : 180.0f), q33.h, 240L);
                                    }
                                    w96Var.f.c(a3i.e(i3), true);
                                } else {
                                    w96Var.h.a(a3i.e(i3), true);
                                }
                                w96Var.b(a3i.f(), true);
                            } else if (i2 == 1) {
                                ((v96) childAt).a();
                            }
                        }
                    }
                }
            }
            if (this.e == null || a3i.f()) {
                return;
            }
            this.e.b();
            this.e = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = a3i.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        a3i.a(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        a3i.k();
        en.s();
        eve.t1(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
