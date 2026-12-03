// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wc8 extends e implements as7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final bw1 I;
    public byte J;
    public boolean K;
    public m8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public a8[] N;
    public FrameLayout O;
    public nw3 P;
    public a66 Q;
    public ImageView R;
    public uc8 S;
    public tb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public vc8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final qp e;
    public final fx4 f;
    public boolean h;
    public byte n;
    public mc9 r;
    public p30 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public wc8(int i, boolean z, boolean z2, bw1 bw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new qp((byte) 4);
        this.f = new fx4(new WeakReference(this), new rt7((byte) 28));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = bw1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void Z(bs6 bs6Var) {
        if (bs6Var != null) {
            ke8 ke8Var = new ke8(0, bs6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            ke8Var.d = text;
            nw3 nw3Var = ke8Var.e0;
            if (nw3Var != null) {
                nw3Var.setText(text);
            }
            ke8Var.t0 = new zo3((Object) this, (byte) 22);
            ke8Var.k0(this.J, this.K);
            presentFragment(ke8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (!z) {
            ke8 ke8Var2 = new ke8(0, bs6Var, hashMap, arrayList, b, z2, this.I, false);
            Editable text2 = this.P.getText();
            this.a = text2;
            ke8Var2.d = text2;
            nw3 nw3Var2 = ke8Var2.e0;
            if (nw3Var2 != null) {
                nw3Var2.setText(text2);
            }
            ke8Var2.t0 = new tc8(this, hashMap, arrayList, (byte) 0);
            ke8Var2.k0(this.J, this.K);
            presentFragment(ke8Var2);
            return;
        }
        se8 se8Var = new se8(hashMap, arrayList, b, z2, this.I);
        Editable text3 = this.P.getText();
        this.a = text3;
        ke8 ke8Var3 = se8Var.a;
        if (ke8Var3 != null) {
            ke8Var3.d = text3;
            nw3 nw3Var3 = ke8Var3.e0;
            if (nw3Var3 != null) {
                nw3Var3.setText(text3);
            }
        }
        tc8 tc8Var = new tc8(this, hashMap, arrayList, (byte) 1);
        ke8Var3.t0 = tc8Var;
        ke8 ke8Var4 = se8Var.b;
        ke8Var4.t0 = tc8Var;
        ke8Var3.u0 = new nz3((Object) se8Var, (byte) 27);
        ke8Var4.u0 = new co4((Object) se8Var, (byte) 26);
        byte b2 = this.J;
        boolean z3 = this.K;
        ke8Var3.k0(b2, z3);
        ke8Var4.k0(b2, z3);
        presentFragment(se8Var);
    }

    public final void a0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.Y == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            cda cdaVar = new cda();
            arrayList2.add(cdaVar);
            if (obj instanceof ls6) {
                ls6 ls6Var = (ls6) obj;
                String str = ls6Var.h;
                if (str != null) {
                    cdaVar.c = str;
                } else {
                    cdaVar.c = ls6Var.I;
                }
                cdaVar.e = ls6Var.c;
                cdaVar.f = ls6Var.g;
                cdaVar.k = ls6Var.s;
                cdaVar.o = ls6Var.b;
                CharSequence charSequence = ls6Var.a;
                cdaVar.d = charSequence != null ? charSequence.toString() : null;
                cdaVar.i = ls6Var.n;
                cdaVar.j = ls6Var.r;
                cdaVar.h = ls6Var.x;
            } else if (obj instanceof ps6) {
                ps6 ps6Var = (ps6) obj;
                String str2 = ps6Var.h;
                if (str2 != null) {
                    cdaVar.c = str2;
                } else {
                    cdaVar.l = ps6Var;
                }
                cdaVar.e = ps6Var.c;
                cdaVar.f = ps6Var.g;
                cdaVar.k = ps6Var.s;
                CharSequence charSequence2 = ps6Var.I;
                cdaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                cdaVar.i = ps6Var.n;
                cdaVar.j = ps6Var.r;
                cdaVar.h = ps6Var.x;
                TLRPC.BotInlineResult botInlineResult = ps6Var.N;
                if (botInlineResult != null && ps6Var.H) {
                    cdaVar.m = botInlineResult;
                    cdaVar.n = ps6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.Y.d(arrayList2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.da));
    }

    public final void b0(boolean z) {
        if (z == (this.O.getTag() != null)) {
            return;
        }
        this.O.setTag(z ? 1 : null);
        if (this.P.getEditText().isFocused()) {
            ol.u1(this.P.getEditText());
        }
        this.P.m(true);
        FrameLayout frameLayout = this.O;
        if (z) {
            frameLayout.setVisibility(0);
            this.Q.setVisibility(0);
        } else {
            frameLayout.setVisibility(4);
            this.Q.setVisibility(4);
        }
        this.Q.setScaleX(z ? 1.0f : 0.2f);
        this.Q.setScaleY(z ? 1.0f : 0.2f);
        this.Q.setAlpha(z ? 1.0f : 0.0f);
        this.T.setScaleX(z ? 1.0f : 0.2f);
        this.T.setScaleY(z ? 1.0f : 0.2f);
        this.T.setAlpha(z ? 1.0f : 0.0f);
        this.O.setTranslationY(z ? 0.0f : ol.M(48.0f));
        this.U.setTranslationY(z ? 0.0f : ol.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = xtb.h5;
        vub.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = xtb.j5;
        vub.l(aVar2, 5, i2, null);
        vub.l(this.actionBar, 1, i2, null);
        vub.l(this.actionBar, 3, xtb.I5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new yv5(this, (byte) 18));
        r6 w = this.actionBar.w();
        if (this.F) {
            w.a(2, R.drawable.outline_header_search).setContentDescription(pf6.M0(2131745551, null));
        }
        r7 a = w.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(pf6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, pf6.M0(2131747510, null));
        uc8 uc8Var = new uc8(this, context);
        this.S = uc8Var;
        vub.h(i, null, uc8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(pf6.M0(2131750437, null));
        mc9 mc9Var = new mc9(context, null);
        this.r = mc9Var;
        mc9Var.setPadding(ol.M(6.0f), ol.M(4.0f), ol.M(6.0f), ol.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new v86(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, tye.e(-1, -1, 51));
        mc9 mc9Var2 = this.r;
        byte b = 10;
        p30 p30Var = new p30(this, context, b);
        this.s = p30Var;
        mc9Var2.setAdapter(p30Var);
        vub.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        byte b2 = 8;
        this.x.setVisibility(8);
        this.x.setText(pf6.M0(2131747898, null));
        this.S.addView(this.x, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new d12((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, tye.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.U.setTranslationY(ol.M(48.0f));
        this.S.addView(this.U, tye.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        vub.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(ol.M(48.0f));
        this.S.addView(this.O, tye.e(-1, 48, 83));
        this.O.setOnTouchListener(new d12((byte) 19));
        nw3 nw3Var = this.P;
        if (nw3Var != null) {
            nw3Var.q();
        }
        this.P = new nw3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(zg7.s1(ygc.t0).H0())});
        this.P.setHint(pf6.M0(2131754447, null));
        zv3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        a66 a66Var = new a66((byte) 7, context, this);
        this.Q = a66Var;
        a66Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, tye.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(xtb.h0(ol.M(56.0f), xtb.w0(null, xtb.S5, false), xtb.w0(null, xtb.T5, false)));
        this.R.setImageResource(R.drawable.attach_send);
        this.R.setImportantForAccessibility(2);
        vub.s(this.R, xtb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new fj(b2));
        this.Q.addView(this.R, tye.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new ov7(this, b));
        this.R.setOnLongClickListener(new lt(this, b2));
        float M = ol.M(12.0f);
        TextPaint textPaint = this.V;
        textPaint.setTextSize(M);
        textPaint.setTypeface(ol.o());
        tb tbVar = new tb((byte) 25, context, this);
        this.T = tbVar;
        tbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, tye.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.E != 0) {
            this.P.setVisibility(8);
        }
        if (this.h && ((arrayList = this.d) == null || arrayList.isEmpty())) {
            this.w.setVisibility(0);
            this.r.setEmptyView(null);
        } else {
            this.w.setVisibility(8);
            this.r.setEmptyView(this.x);
        }
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.X9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nw3 nw3Var = this.P;
        if (nw3Var == null || !nw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        nw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        mc9 mc9Var = this.r;
        if (mc9Var != null) {
            mc9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        ix4 a = ix4.a();
        ArrayList arrayList2 = a.c;
        fx4 fx4Var = this.f;
        if (!arrayList2.contains(fx4Var)) {
            arrayList2.add(fx4Var);
        }
        ex4 ex4Var = a.d;
        sc8 sc8Var = new sc8(this, 0 == true ? 1 : 0);
        qp qpVar = this.e;
        qpVar.q(ex4Var, sc8Var);
        if (((ex4) qpVar.b) != null) {
            byte b = this.E;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.F) ? (ArrayList) qpVar.e : (ArrayList) qpVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        es7.f(this.currentAccount).b(this, es7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        nw3 nw3Var = this.P;
        if (nw3Var != null) {
            nw3Var.q();
        }
        ix4.a().c(this.f);
        es7.f(this.currentAccount).n(this, es7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        p30 p30Var = this.s;
        if (p30Var != null) {
            p30Var.f();
        }
        nw3 nw3Var = this.P;
        if (nw3Var != null) {
            nw3Var.v();
        }
        mc9 mc9Var = this.r;
        if (mc9Var != null) {
            mc9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }
}
