// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wb8 extends e implements fq7 {
    public final int A0;
    public final qb8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final mp6 N;
    public a89 O;
    public st P;
    public tb8 Q;
    public r0b R;
    public cl2 S;
    public t7 T;
    public c8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final ku1 Y;
    public d99 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public ks5 e0;
    public final ArrayList f;
    public wb f0;
    public View g0;
    public final HashMap h;
    public zu3 h0;
    public ImageView i0;
    public sb8 j0;
    public byte k0;
    public final TextPaint l0;
    public final RectF m0;
    public final ArrayList n;
    public final Paint n0;
    public AnimatorSet o0;
    public boolean p0;
    public o8 q0;
    public boolean r;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout r0;
    public boolean s;
    public c8[] s0;
    public String t0;
    public boolean u0;
    public final boolean v0;
    public String w;
    public ub8 w0;
    public String x;
    public vb8 x0;
    public int y;
    public final int y0;
    public final int z0;

    /* JADX WARN: Multi-variable type inference failed */
    public wb8(int i, mp6 mp6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, ku1 ku1Var, boolean z2) {
        super(null);
        this.f = new ArrayList();
        this.h = new HashMap();
        this.n = new ArrayList();
        this.s = true;
        this.M = true;
        this.V = 100;
        this.k0 = (byte) 3;
        this.l0 = new TextPaint(1);
        this.m0 = new RectF();
        this.n0 = new Paint(1);
        this.u0 = true;
        this.B0 = new qb8(this);
        this.N = mp6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = ku1Var;
        this.I = z;
        this.v0 = z2;
        if (mp6Var == null) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("web_recent_search", 0);
            int i3 = sharedPreferences.getInt("count", 0);
            for (int i4 = 0; i4 < i3; i4++) {
                String string = sharedPreferences.getString("recent" + i4, null);
                if (string == null) {
                    break;
                }
                this.n.add(string);
            }
        }
        if (z2) {
            this.y0 = eve.dh;
            this.z0 = eve.Qg;
            this.A0 = eve.Rg;
        } else {
            this.y0 = eve.b5;
            this.z0 = eve.d5;
            this.A0 = eve.C5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        fwe.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        fwe.l(aVar2, 5, i2, null);
        fwe.l(this.actionBar, 1, i2, null);
        byte b = 3;
        fwe.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        mp6 mp6Var = this.N;
        if (mp6Var != null) {
            this.actionBar.setTitle(mp6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(md6.M0(2131745290, null));
        } else if (z) {
            this.actionBar.setTitle(md6.M0(2131745293, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 26));
        byte b2 = 8;
        byte b3 = 2;
        if (this.p0) {
            t7 a = this.actionBar.y().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new mq6(this, b2));
            this.U = a.e(1, R.drawable.msg_list, md6.M0(2131744868, null));
            a.e(2, R.drawable.msg_openin, md6.M0(2131747328, null));
        }
        if (mp6Var == null) {
            t7 a2 = this.actionBar.y().a(0, R.drawable.outline_header_search);
            a2.O();
            a2.L = new tn0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            fwe.X(searchField, i2, null);
            fwe.v(searchField, i2, null);
            fwe.D(searchField, eve.Ge, null);
            if (!z) {
                this.T.setSearchFieldHint(md6.M0(2131745290, null));
            } else if (z) {
                this.T.setSearchFieldHint(md6.M0(2131745293, null));
            }
        }
        sb8 sb8Var = new sb8(this, context);
        this.j0 = sb8Var;
        fwe.h(i, null, sb8Var);
        this.fragmentView = this.j0;
        a89 a89Var = new a89(context, null);
        this.O = a89Var;
        a89Var.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        a89 a89Var2 = this.O;
        tb8 tb8Var = new tb8(4);
        this.Q = tb8Var;
        a89Var2.setLayoutManager(tb8Var);
        this.Q.O = new rv(this, (byte) 16);
        this.j0.addView(this.O, f2i.e(-1, -1, 51));
        a89 a89Var3 = this.O;
        byte b4 = 20;
        st stVar = new st(b4, context, this);
        this.P = stVar;
        a89Var3.setAdapter(stVar);
        fwe.H(this.O, i, null);
        this.O.setOnItemClickListener(new ah4(this, b4));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new pb8(this, b));
        }
        d99 d99Var = new d99(new i88(this, b3));
        this.Z = d99Var;
        if (this.L != 1) {
            this.O.k(d99Var);
        }
        cl2 cl2Var = new cl2(context, getResourceProvider(), b);
        this.S = cl2Var;
        cl2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        r0b r0bVar = new r0b(context, this.S, 1, getResourceProvider());
        this.R = r0bVar;
        r0bVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        fwe.X(this.R.d, eve.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        r0b r0bVar2 = this.R;
        if (mp6Var != null) {
            r0bVar2.d.setText(md6.M0(2131747716, null));
        } else {
            r0bVar2.d.setText(md6.M0(2131747705, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, f2i.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new d67(this, (byte) 6));
        if (mp6Var == null) {
            w0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.g0.setTranslationY(pm.M(48.0f));
            this.j0.addView(this.g0, f2i.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            fwe.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(pm.M(48.0f));
            this.j0.addView(this.d0, f2i.e(-1, 48, 83));
            this.d0.setOnTouchListener(new a42((byte) 16));
            zu3 zu3Var = this.h0;
            if (zu3Var != null) {
                zu3Var.q();
            }
            this.h0 = new zu3(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(rd7.w1(yhf.w0).J0())});
            this.h0.setHint(md6.M0(2131754447, null));
            this.h0.v();
            ou3 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            this.h0.getEditText().addTextChangedListener(new jx4(this, (byte) 18));
            ks5 ks5Var = new ks5((byte) 12, context, this);
            this.e0 = ks5Var;
            ks5Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, f2i.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(eve.g0(pm.M(56.0f), eve.v0(null, eve.M5, false), eve.v0(null, eve.N5, false)));
            this.i0.setImageResource(R.drawable.attach_send);
            this.i0.setImportantForAccessibility(2);
            fwe.s(this.i0, eve.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new jk((byte) 8));
            this.e0.addView(this.i0, f2i.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new gl6(this, (byte) 20));
            this.i0.setOnLongClickListener(new lu(this, (byte) 10));
            float M = pm.M(12.0f);
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(pm.o());
            wb wbVar = new wb((byte) 28, context, this);
            this.f0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, f2i.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        this.e = !(mp6Var == null && z && !z) && this.M;
        this.O.setEmptyView(this.R);
        a89 a89Var4 = this.O;
        a89Var4.a2 = true;
        a89Var4.b2 = false;
        v0(0);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, this.y0));
        arrayList.add(new hwe(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, this.y0));
        arrayList.add(new hwe(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, this.z0));
        arrayList.add(new hwe(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, this.z0));
        arrayList.add(new hwe(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, this.A0));
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, this.z0));
        t7 t7Var = this.T;
        arrayList.add(new hwe(t7Var != null ? t7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, this.z0));
        arrayList.add(new hwe(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, this.y0));
        arrayList.add(new hwe(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.R9));
        return arrayList;
    }

    public final int h0(int i, Object obj) {
        boolean z = obj instanceof vp6;
        Object valueOf = z ? Integer.valueOf(((vp6) obj).C) : obj instanceof zp6 ? ((zp6) obj).B : null;
        if (valueOf == null) {
            return -1;
        }
        HashMap hashMap = this.b;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = this.c;
        if (!containsKey) {
            hashMap.put(valueOf, obj);
            arrayList.add(valueOf);
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (this.e) {
            u0();
        }
        if (i >= 0) {
            if (z) {
                ((vp6) obj).e();
            } else if (obj instanceof zp6) {
                ((zp6) obj).e();
            }
            this.B0.X(i);
        }
        return indexOf;
    }

    public final void i0() {
        this.n.clear();
        st stVar = this.P;
        if (stVar != null) {
            stVar.f();
        }
        this.R.e(false, true);
        n0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return pm.B(eve.v0(null, eve.U6, false)) > 0.721f;
    }

    public final qa8 j0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof qa8) {
                qa8 qa8Var = (qa8) childAt;
                int intValue = ((Integer) qa8Var.getTag()).intValue();
                mp6 mp6Var = this.N;
                if (mp6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= mp6Var.e.size())) {
                    if (intValue == i) {
                        return qa8Var;
                    }
                }
            }
        }
        return null;
    }

    public final /* synthetic */ void k0(TLObject tLObject, boolean z) {
        mid midVar = (mid) tLObject;
        rd7.w1(this.currentAccount).o4(midVar.users, false);
        rd7.w1(this.currentAccount).h4(midVar.chats, false);
        hg7.c0(this.currentAccount).s1(midVar.users, midVar.chats, true, true);
        String str = this.K;
        this.K = null;
        p0(str, "", z, false);
    }

    public final void l0(View view, Object obj) {
        boolean z = h0(-1, obj) == -1;
        if (view instanceof aea) {
            ((aea) view).b(this.c.contains(Integer.valueOf(((vp6) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        v0(z ? 1 : 2);
        this.w0.k();
    }

    public final void m0(EditTextBoldCursor editTextBoldCursor) {
        if (editTextBoldCursor.getText().length() == 0) {
            return;
        }
        String obj = editTextBoldCursor.getText().toString();
        this.f.clear();
        this.h.clear();
        this.s = true;
        p0(obj, "", this.a, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.R.d.setText(md6.M0(2131747705, null));
        } else {
            this.R.d.setText(md6.a0("NoResultFoundFor", null, 2131747702, this.w));
        }
        w0();
    }

    public final void n0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(dja.j(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        zu3 zu3Var = this.h0;
        if (zu3Var == null || !zu3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        zu3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        jq7.f(this.currentAccount).n(this, jq7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        zu3 zu3Var = this.h0;
        if (zu3Var != null) {
            zu3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        a89 a89Var = this.O;
        if (a89Var == null) {
            return;
        }
        if (!this.h0.e) {
            a89Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.P;
        if (stVar != null) {
            stVar.f();
        }
        zu3 zu3Var = this.h0;
        if (zu3Var != null) {
            zu3Var.v();
        }
        t7 t7Var = this.T;
        if (t7Var != null) {
            t7Var.H(true);
            if (!TextUtils.isEmpty(this.t0)) {
                this.T.Q(this.t0, false);
                this.t0 = null;
                m0(this.T.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        t7 t7Var;
        if (!z || (t7Var = this.T) == null) {
            return;
        }
        pm.J3(t7Var.getSearchField());
    }

    public final void p0(String str, String str2, boolean z, boolean z2) {
        if (this.r) {
            this.r = false;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
                this.y = 0;
            }
        }
        this.K = str;
        this.r = true;
        rd7 w1 = rd7.w1(this.currentAccount);
        rd7 w12 = rd7.w1(this.currentAccount);
        TLObject g2 = w1.g2(z ? w12.u3 : w12.v3);
        if (!(g2 instanceof w8d)) {
            if (!z2 || this.J) {
                return;
            }
            this.J = true;
            s5e s5eVar = new s5e();
            rd7 w13 = rd7.w1(this.currentAccount);
            s5eVar.username = z ? w13.u3 : w13.v3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(s5eVar, new r91(this, z, (byte) 10));
            return;
        }
        w8d w8dVar = (w8d) g2;
        xae xaeVar = new xae();
        xaeVar.query = str == null ? "" : str;
        xaeVar.bot = rd7.w1(this.currentAccount).u1(w8dVar);
        xaeVar.offset = str2;
        ku1 ku1Var = this.Y;
        if (ku1Var != null) {
            long a = ku1Var.a();
            if (pth.B(a)) {
                xaeVar.peer = new z2c();
            } else {
                xaeVar.peer = getMessagesController().n1(a);
            }
        } else {
            xaeVar.peer = new z2c();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(xaeVar, new qb7(this, str, i, z, w8dVar));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void r0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.w0 == null || this.W) {
            return;
        }
        zu3 zu3Var = this.h0;
        if (zu3Var != null && zu3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof vp6) {
                ((vp6) obj).a = this.h0.getText().toString();
            } else if (obj instanceof zp6) {
                ((zp6) obj).I = this.h0.getText().toString();
            }
        }
        this.W = true;
        this.w0.v(i, false, z);
        if (this.X != 2) {
            ub8 ub8Var = this.w0;
            if (ub8Var == null || ub8Var.g()) {
                finishFragment();
            }
        }
    }

    public final void s0(int i, boolean z) {
        this.L = i;
        this.M = z;
        if (i <= 0 || !this.a) {
            return;
        }
        this.L = 1;
    }

    public final boolean t0(boolean z, boolean z2) {
        if (this.h0 != null) {
            if (z != (this.d0.getTag() != null)) {
                AnimatorSet animatorSet = this.o0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.d0.setTag(z ? 1 : null);
                if (this.h0.getEditText().isFocused()) {
                    pm.x1(this.h0.getEditText());
                }
                this.h0.m(true);
                if (z) {
                    this.d0.setVisibility(0);
                    this.e0.setVisibility(0);
                }
                if (!z2) {
                    this.e0.setScaleX(z ? 1.0f : 0.2f);
                    this.e0.setScaleY(z ? 1.0f : 0.2f);
                    this.e0.setAlpha(z ? 1.0f : 0.0f);
                    this.f0.setScaleX(z ? 1.0f : 0.2f);
                    this.f0.setScaleY(z ? 1.0f : 0.2f);
                    this.f0.setAlpha(z ? 1.0f : 0.0f);
                    this.d0.setTranslationY(z ? 0.0f : pm.M(48.0f));
                    this.g0.setTranslationY(z ? 0.0f : pm.M(48.0f));
                    if (!z) {
                        this.d0.setVisibility(4);
                        this.e0.setVisibility(4);
                    }
                    return true;
                }
                this.o0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                ks5 ks5Var = this.e0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(ks5Var, (Property<ks5, Float>) property, z ? 1.0f : 0.2f));
                ks5 ks5Var2 = this.e0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(ks5Var2, (Property<ks5, Float>) property2, z ? 1.0f : 0.2f));
                ks5 ks5Var3 = this.e0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(ks5Var3, (Property<ks5, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.d0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : pm.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.g0, (Property<View, Float>) property4, z ? 0.0f : pm.M(48.0f)));
                this.o0.playTogether(arrayList);
                this.o0.setInterpolator(new DecelerateInterpolator());
                this.o0.setDuration(180L);
                this.o0.addListener(new ph4(this, z, (byte) 20));
                this.o0.start();
                return true;
            }
        }
        return false;
    }

    public final void u0() {
        if (this.e) {
            int childCount = this.O.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.O.getChildAt(i);
                boolean z = childAt instanceof qa8;
                mp6 mp6Var = this.N;
                ArrayList arrayList = this.c;
                if (z) {
                    qa8 qa8Var = (qa8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (mp6Var != null) {
                        qa8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((vp6) mp6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        qa8Var.setNum(this.e ? arrayList.indexOf(((zp6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof aea) {
                    ((aea) childAt).b(arrayList.indexOf(Integer.valueOf(((vp6) mp6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
                }
            }
        }
    }

    public final void v0(int i) {
        int size = this.b.size();
        wb wbVar = this.f0;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            this.f0.setPivotY(0.0f);
            t0(false, i != 0);
            return;
        }
        wbVar.invalidate();
        if (t0(true, i != 0) || i == 0) {
            this.f0.setPivotX(0.0f);
            this.f0.setPivotY(0.0f);
            return;
        }
        this.f0.setPivotX(pm.M(21.0f));
        this.f0.setPivotY(pm.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void w0() {
        String str;
        st stVar = this.P;
        if (stVar != null) {
            stVar.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.R.e(true, true);
        } else {
            this.R.e(false, true);
        }
    }
}
