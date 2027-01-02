// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Property;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zt5 extends e implements fq7, View.OnClickListener, s84, iag {
    public final HashMap H;
    public final ArrayList I;
    public we5 J;
    public int K;
    public int L;
    public int M;
    public final t84 a;
    public jq4 b;
    public zja c;
    public xt5 d;
    public ScrollView e;
    public yt5 f;
    public a89 h;
    public h66 n;
    public r0b r;
    public c40 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public zt5() {
        super(null);
        this.a = new t84(3, this, q33.h, 350L, 0.0f);
        this.H = new HashMap();
        this.I = new ArrayList();
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            h0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override // iag
    public final View Y() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.Ki));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.Ji));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.y = false;
        this.I.clear();
        this.H.clear();
        this.J = null;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131748793, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, r0));
        zja a = this.simpleActionBar.E().a(1, R.drawable.outline_header_search);
        this.c = a;
        a.setContentDescription(md6.M0(2131745365, null));
        zja zjaVar = this.c;
        zjaVar.O();
        zjaVar.H0 = new m30(this, (byte) 13);
        this.c.setSearchFieldHint(md6.M0(2131745365, null));
        ks5 ks5Var = new ks5(r0, context, this);
        this.fragmentView = ks5Var;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        yt5 yt5Var = new yt5(this, context);
        this.f = yt5Var;
        this.e.addView(yt5Var, f2i.c(-2.0f, -1));
        this.d = new xt5(this, context);
        fl4 fl4Var = new fl4(context, null);
        fl4Var.setViewType(6);
        fl4Var.x = false;
        r0b r0bVar = new r0b(context, fl4Var, 0, null);
        this.r = r0bVar;
        r0bVar.addView(fl4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(md6.M0(2131747759, null));
        this.r.e.setText("");
        this.r.e(wu2.r(this.currentAccount).y(), true);
        this.n = new h66(1, false);
        this.s = new c40(this, context);
        a89 a89Var = new a89(context, null);
        this.h = a89Var;
        a89Var.z1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        this.h.setVerticalScrollbarPosition(md6.a0 ? (byte) 1 : (byte) 2);
        ks5Var.addView(this.h, f2i.c(-1.0f, -1));
        ks5Var.addView(this.r);
        this.h.setOnItemClickListener(new ah4(this, (byte) 8));
        this.h.setOnScrollListener(new un2(this, (byte) 25));
        ye0 ye0Var = new ye0(false);
        ye0Var.l = (short) 180;
        ye0Var.invalidateSelf();
        jq4 jq4Var = new jq4(this.resourceProvider, context, false);
        this.b = jq4Var;
        jq4Var.c.setImageDrawable(ye0Var);
        this.b.e(false, false);
        this.b.setContentDescription(md6.M0(2131747786, null));
        this.b.setOnClickListener(new gz4(this, (byte) 16));
        c40 c40Var = this.s;
        if (c40Var != null && !this.y) {
            this.r.setVisibility(c40Var.b() != 2 ? 4 : 0);
        }
        ks5Var.addView(this.d, f2i.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        ks5Var.addView(this.b, jq4.b());
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        r0b r0bVar;
        if (i == jq7.O) {
            j0();
        } else {
            if (i != jq7.N || (r0bVar = this.r) == null) {
                return;
            }
            r0bVar.e(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f7));
        arrayList.add(new hwe(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.g7));
        arrayList.add(new hwe(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.h7));
        arrayList.add(new hwe(this.h, 4, new Class[]{yu5.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.Ji));
        arrayList.add(new hwe(this.h, 4, new Class[]{yu5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.c7));
        arrayList.add(new hwe(this.h, 4, new Class[]{yu5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.e7));
        arrayList.add(new hwe(this.h, 262148, new Class[]{yu5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (gwe) null, eve.h6));
        arrayList.add(new hwe(this.f, 0, new Class[]{we5.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Li));
        arrayList.add(new hwe(this.f, 0, new Class[]{we5.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Mi));
        return arrayList;
    }

    public final void h0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = pm.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        wh0.i(this.h, this.K, this.L, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.K, 0, this.L);
    }

    public final void i0() {
        this.y = false;
        c40 c40Var = this.s;
        if (c40Var.e) {
            c40Var.e = false;
            c40Var.f();
        }
        this.s.F(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(md6.M0(2131747759, null));
        this.r.e.setText("");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ArrayList arrayList = new ArrayList(wu2.r(this.currentAccount).e0);
        this.w = arrayList;
        Collections.sort(arrayList, new mz2((byte) 28));
        r0b r0bVar = this.r;
        if (r0bVar != null) {
            r0bVar.e(false, true);
        }
        c40 c40Var = this.s;
        if (c40Var != null) {
            c40Var.f();
        }
    }

    public final void k0(int i, View view) {
        yu5 yu5Var;
        tu2 contact;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = wu2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
                return;
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        if (!(view instanceof yu5) || (contact = (yu5Var = (yu5) view).getContact()) == null) {
            return;
        }
        we5 we5Var = (we5) this.H.get(contact.b);
        if (we5Var != null) {
            this.f.a(we5Var);
        } else {
            we5 we5Var2 = new we5(getParentActivity(), null, contact, true, this.resourceProvider);
            yt5 yt5Var = this.f;
            ArrayList arrayList = yt5Var.c;
            zt5 zt5Var = yt5Var.f;
            zt5Var.I.add(we5Var2);
            zt5Var.H.put(we5Var2.getKey(), we5Var2);
            AnimatorSet animatorSet = yt5Var.a;
            if (animatorSet != null) {
                animatorSet.setupEndValues();
                yt5Var.a.cancel();
            }
            yt5Var.b = false;
            AnimatorSet animatorSet2 = new AnimatorSet();
            yt5Var.a = animatorSet2;
            animatorSet2.addListener(new xe4((Object) yt5Var, (byte) 16));
            yt5Var.a.setInterpolator(q33.h);
            yt5Var.a.setDuration(320L);
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(we5Var2, (Property<we5, Float>) View.SCALE_X, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(we5Var2, (Property<we5, Float>) View.SCALE_Y, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(we5Var2, (Property<we5, Float>) View.ALPHA, 0.0f, 1.0f));
            yt5Var.addView(we5Var2);
            zt5Var.e.post(new c55(yt5Var, (byte) 29));
            we5Var2.setOnClickListener(this);
        }
        this.b.e(!this.I.isEmpty(), true);
        boolean z = we5Var == null;
        cg2 cg2Var = yu5Var.e;
        if (cg2Var != null) {
            cg2Var.a(z, true);
        }
    }

    public final void l0() {
        ArrayList arrayList = this.I;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tu2 contact = ((we5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", wu2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            xc4.g(e, true);
        }
        finishFragment();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        yu5 yu5Var;
        tu2 contact;
        we5 we5Var = (we5) view;
        if (!we5Var.H) {
            we5 we5Var2 = this.J;
            if (we5Var2 != null) {
                we5Var2.a();
            }
            this.J = we5Var;
            we5Var.b();
            return;
        }
        this.J = null;
        this.f.a(we5Var);
        this.b.e(!this.I.isEmpty(), true);
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if ((childAt instanceof yu5) && (contact = (yu5Var = (yu5) childAt).getContact()) != null) {
                boolean containsKey = this.H.containsKey(contact.b);
                cg2 cg2Var = yu5Var.e;
                if (cg2Var != null) {
                    cg2Var.a(containsKey, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.O);
        jq7.f(this.currentAccount).b(this, jq7.N);
        j0();
        if (!yhf.h(this.currentAccount).L) {
            wu2.r(this.currentAccount).l();
            yhf.h(this.currentAccount).L = true;
            yhf.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.O);
        jq7.f(this.currentAccount).n(this, jq7.N);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.K = i2;
        this.L = i4;
        h0();
        xt5 xt5Var = this.d;
        if (xt5Var != null) {
            xt5Var.setTranslationY(pm.M(4.0f) + a.getCurrentActionBarHeight() + this.K);
        }
        jq4 jq4Var = this.b;
        if (jq4Var != null) {
            jq4Var.setTranslationY(-Math.max(this.L, this.M));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a89 a89Var = this.h;
            if (a89Var != null) {
                a89Var.F1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof we5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // iag
    public final void q(mbg mbgVar) {
        this.M = mbgVar.a.f(8).d;
        jq4 jq4Var = this.b;
        if (jq4Var != null) {
            jq4Var.setTranslationY(-Math.max(this.L, r2));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // iag
    public final void W() {
    }

    @Override // iag
    public final void y() {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
