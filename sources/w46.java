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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w46 extends e implements m28, View.OnClickListener, zf4, e7f {
    public final HashMap H;
    public final ArrayList I;
    public ap5 J;
    public int K;
    public int L;
    public int M;
    public final ag4 a;
    public py4 b;
    public v3b c;
    public u46 d;
    public ScrollView e;
    public v46 f;
    public pn9 h;
    public vh6 n;
    public ilb r;
    public t46 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public w46() {
        super(null);
        this.a = new ag4(3, this, c93.h, 350L, 0.0f);
        this.H = new HashMap();
        this.I = new ArrayList();
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            j0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override // e7f
    public final View X() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.Ki));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.Ji));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.y = false;
        this.I.clear();
        this.H.clear();
        this.J = null;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131748793, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 0));
        v3b a = this.simpleActionBar.E().a(1, R.drawable.outline_header_search);
        this.c = a;
        a.setContentDescription(oo6.M0(2131745398, null));
        v3b v3bVar = this.c;
        v3bVar.N();
        v3bVar.H0 = new h40(this, (byte) 13);
        this.c.setSearchFieldHint(oo6.M0(2131745398, null));
        me meVar = new me((byte) 29, context, (Object) this);
        this.fragmentView = meVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        v46 v46Var = new v46(this, context);
        this.f = v46Var;
        this.e.addView(v46Var, hyg.c(-2.0f, -1));
        this.d = new u46(this, context);
        ht4 ht4Var = new ht4(context, null);
        ht4Var.setViewType(6);
        ht4Var.x = false;
        ilb ilbVar = new ilb(context, ht4Var, 0, null);
        this.r = ilbVar;
        ilbVar.addView(ht4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(oo6.M0(2131747792, null));
        this.r.e.setText("");
        this.r.e(a03.r(this.currentAccount).y(), true);
        this.n = new vh6(1, false);
        this.s = new t46(this, context);
        pn9 pn9Var = new pn9(context, null);
        this.h = pn9Var;
        pn9Var.z1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        this.h.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        meVar.addView(this.h, hyg.c(-1.0f, -1));
        meVar.addView(this.r);
        this.h.setOnItemClickListener(new to4(this, (byte) 8));
        this.h.setOnScrollListener(new ss2(this, (byte) 24));
        yf0 yf0Var = new yf0(false);
        yf0Var.l = (short) 180;
        yf0Var.invalidateSelf();
        py4 py4Var = new py4(this.resourceProvider, context, false);
        this.b = py4Var;
        py4Var.c.setImageDrawable(yf0Var);
        this.b.e(false, false);
        this.b.setContentDescription(oo6.M0(2131747819, null));
        this.b.setOnClickListener(new s75(this, (byte) 16));
        t46 t46Var = this.s;
        if (t46Var != null && !this.y) {
            this.r.setVisibility(t46Var.b() != 2 ? (byte) 4 : (byte) 0);
        }
        meVar.addView(this.d, hyg.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        meVar.addView(this.b, py4.b());
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ilb ilbVar;
        if (i == q28.O) {
            l0();
        } else {
            if (i != q28.N || (ilbVar = this.r) == null) {
                return;
            }
            ilbVar.e(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f7));
        arrayList.add(new jrd(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.g7));
        arrayList.add(new jrd(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.h7));
        arrayList.add(new jrd(this.h, 4, new Class[]{b66.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.Ji));
        arrayList.add(new jrd(this.h, 4, new Class[]{b66.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.c7));
        arrayList.add(new jrd(this.h, 4, new Class[]{b66.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.e7));
        arrayList.add(new jrd(this.h, 262148, new Class[]{b66.class}, new String[]{"statusTextView"}, (Drawable[]) null, (ird) null, fqd.h6));
        arrayList.add(new jrd(this.f, 0, new Class[]{ap5.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Li));
        arrayList.add(new jrd(this.f, 0, new Class[]{ap5.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Mi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = an.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        wi0.i(this.h, this.K, this.L, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.K, 0, this.L);
    }

    public final void k0() {
        this.y = false;
        t46 t46Var = this.s;
        if (t46Var.h) {
            t46Var.h = false;
            t46Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(oo6.M0(2131747792, null));
        this.r.e.setText("");
    }

    public final void l0() {
        ArrayList arrayList = new ArrayList(a03.r(this.currentAccount).e0);
        this.w = arrayList;
        Collections.sort(arrayList, new u43((byte) 27));
        ilb ilbVar = this.r;
        if (ilbVar != null) {
            ilbVar.e(false, true);
        }
        t46 t46Var = this.s;
        if (t46Var != null) {
            t46Var.f();
        }
    }

    public final void m0(int i, View view) {
        b66 b66Var;
        xz2 contact;
        byte b = 1;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = a03.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
                return;
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        if (!(view instanceof b66) || (contact = (b66Var = (b66) view).getContact()) == null) {
            return;
        }
        ap5 ap5Var = (ap5) this.H.get(contact.b);
        if (ap5Var != null) {
            this.f.a(ap5Var);
        } else {
            ap5 ap5Var2 = new ap5(getParentActivity(), null, contact, true, this.resourceProvider);
            v46 v46Var = this.f;
            ArrayList arrayList = v46Var.c;
            w46 w46Var = v46Var.f;
            w46Var.I.add(ap5Var2);
            w46Var.H.put(ap5Var2.getKey(), ap5Var2);
            AnimatorSet animatorSet = v46Var.a;
            if (animatorSet != null) {
                animatorSet.setupEndValues();
                v46Var.a.cancel();
            }
            v46Var.b = false;
            AnimatorSet animatorSet2 = new AnimatorSet();
            v46Var.a = animatorSet2;
            animatorSet2.addListener(new io4((Object) v46Var, (byte) 15));
            v46Var.a.setInterpolator(c93.h);
            v46Var.a.setDuration(320L);
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(ap5Var2, (Property<ap5, Float>) View.SCALE_X, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ap5Var2, (Property<ap5, Float>) View.SCALE_Y, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ap5Var2, (Property<ap5, Float>) View.ALPHA, 0.0f, 1.0f));
            v46Var.addView(ap5Var2);
            w46Var.e.post(new k46(v46Var, b));
            ap5Var2.setOnClickListener(this);
        }
        this.b.e(!this.I.isEmpty(), true);
        boolean z = ap5Var == null;
        vk2 vk2Var = b66Var.e;
        if (vk2Var != null) {
            vk2Var.a(z, true);
        }
    }

    public final void n0() {
        ArrayList arrayList = this.I;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                xz2 contact = ((ap5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", a03.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            lk4.g(e, true);
        }
        finishFragment();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b66 b66Var;
        xz2 contact;
        ap5 ap5Var = (ap5) view;
        if (!ap5Var.H) {
            ap5 ap5Var2 = this.J;
            if (ap5Var2 != null) {
                ap5Var2.a();
            }
            this.J = ap5Var;
            ap5Var.b();
            return;
        }
        this.J = null;
        this.f.a(ap5Var);
        this.b.e(!this.I.isEmpty(), true);
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if ((childAt instanceof b66) && (contact = (b66Var = (b66) childAt).getContact()) != null) {
                boolean containsKey = this.H.containsKey(contact.b);
                vk2 vk2Var = b66Var.e;
                if (vk2Var != null) {
                    vk2Var.a(containsKey, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        q28.f(this.currentAccount).b(this, q28.O);
        q28.f(this.currentAccount).b(this, q28.N);
        l0();
        if (!aee.h(this.currentAccount).L) {
            a03.r(this.currentAccount).l();
            aee.h(this.currentAccount).L = true;
            aee.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.f(this.currentAccount).n(this, q28.O);
        q28.f(this.currentAccount).n(this, q28.N);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.K = i2;
        this.L = i4;
        j0();
        u46 u46Var = this.d;
        if (u46Var != null) {
            u46Var.setTranslationY(an.M(4.0f) + a.getCurrentActionBarHeight() + this.K);
        }
        py4 py4Var = this.b;
        if (py4Var != null) {
            py4Var.setTranslationY(-Math.max(this.L, this.M));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            pn9 pn9Var = this.h;
            if (pn9Var != null) {
                pn9Var.F1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof ap5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // e7f
    public final void q(h8f h8fVar) {
        this.M = h8fVar.a.f(8).d;
        py4 py4Var = this.b;
        if (py4Var != null) {
            py4Var.setTranslationY(-Math.max(this.L, r2));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // e7f
    public final void V() {
    }

    @Override // e7f
    public final void y() {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
