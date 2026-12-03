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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vc8 extends e implements zr7 {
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
    public z56 Q;
    public ImageView R;
    public tc8 S;
    public tb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public uc8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final qp e;
    public final ex4 f;
    public boolean h;
    public byte n;
    public lc9 r;
    public p30 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public vc8(int i, boolean z, boolean z2, bw1 bw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new qp((byte) 4);
        this.f = new ex4(new WeakReference(this), new qt7((byte) 28));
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

    public final void Z(as6 as6Var) {
        if (as6Var != null) {
            je8 je8Var = new je8(0, as6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            je8Var.d = text;
            nw3 nw3Var = je8Var.e0;
            if (nw3Var != null) {
                nw3Var.setText(text);
            }
            je8Var.t0 = new zo3((Object) this, (byte) 22);
            je8Var.k0(this.J, this.K);
            presentFragment(je8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (!z) {
            je8 je8Var2 = new je8(0, as6Var, hashMap, arrayList, b, z2, this.I, false);
            Editable text2 = this.P.getText();
            this.a = text2;
            je8Var2.d = text2;
            nw3 nw3Var2 = je8Var2.e0;
            if (nw3Var2 != null) {
                nw3Var2.setText(text2);
            }
            je8Var2.t0 = new sc8(this, hashMap, arrayList, (byte) 0);
            je8Var2.k0(this.J, this.K);
            presentFragment(je8Var2);
            return;
        }
        re8 re8Var = new re8(hashMap, arrayList, b, z2, this.I);
        Editable text3 = this.P.getText();
        this.a = text3;
        je8 je8Var3 = re8Var.a;
        if (je8Var3 != null) {
            je8Var3.d = text3;
            nw3 nw3Var3 = je8Var3.e0;
            if (nw3Var3 != null) {
                nw3Var3.setText(text3);
            }
        }
        sc8 sc8Var = new sc8(this, hashMap, arrayList, (byte) 1);
        je8Var3.t0 = sc8Var;
        je8 je8Var4 = re8Var.b;
        je8Var4.t0 = sc8Var;
        je8Var3.u0 = new nz3((Object) re8Var, (byte) 27);
        je8Var4.u0 = new bo4((Object) re8Var, (byte) 26);
        byte b2 = this.J;
        boolean z3 = this.K;
        je8Var3.k0(b2, z3);
        je8Var4.k0(b2, z3);
        presentFragment(re8Var);
    }

    public final void a0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.Y == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            bda bdaVar = new bda();
            arrayList2.add(bdaVar);
            if (obj instanceof ks6) {
                ks6 ks6Var = (ks6) obj;
                String str = ks6Var.h;
                if (str != null) {
                    bdaVar.c = str;
                } else {
                    bdaVar.c = ks6Var.I;
                }
                bdaVar.e = ks6Var.c;
                bdaVar.f = ks6Var.g;
                bdaVar.k = ks6Var.s;
                bdaVar.o = ks6Var.b;
                CharSequence charSequence = ks6Var.a;
                bdaVar.d = charSequence != null ? charSequence.toString() : null;
                bdaVar.i = ks6Var.n;
                bdaVar.j = ks6Var.r;
                bdaVar.h = ks6Var.x;
            } else if (obj instanceof os6) {
                os6 os6Var = (os6) obj;
                String str2 = os6Var.h;
                if (str2 != null) {
                    bdaVar.c = str2;
                } else {
                    bdaVar.l = os6Var;
                }
                bdaVar.e = os6Var.c;
                bdaVar.f = os6Var.g;
                bdaVar.k = os6Var.s;
                CharSequence charSequence2 = os6Var.I;
                bdaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                bdaVar.i = os6Var.n;
                bdaVar.j = os6Var.r;
                bdaVar.h = os6Var.x;
                TLRPC.BotInlineResult botInlineResult = os6Var.N;
                if (botInlineResult != null && os6Var.H) {
                    bdaVar.m = botInlineResult;
                    bdaVar.n = os6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.Y.d(arrayList2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.da));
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
        int i = wtb.h5;
        uub.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = wtb.j5;
        uub.l(aVar2, 5, i2, null);
        uub.l(this.actionBar, 1, i2, null);
        uub.l(this.actionBar, 3, wtb.I5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 18));
        r6 w = this.actionBar.w();
        if (this.F) {
            w.a(2, R.drawable.outline_header_search).setContentDescription(of6.M0(2131745551, null));
        }
        r7 a = w.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(of6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, of6.M0(2131747510, null));
        tc8 tc8Var = new tc8(this, context);
        this.S = tc8Var;
        uub.h(i, null, tc8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(of6.M0(2131750437, null));
        lc9 lc9Var = new lc9(context, null);
        this.r = lc9Var;
        lc9Var.setPadding(ol.M(6.0f), ol.M(4.0f), ol.M(6.0f), ol.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new u86(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, sye.e(-1, -1, 51));
        lc9 lc9Var2 = this.r;
        byte b = 10;
        p30 p30Var = new p30(this, context, b);
        this.s = p30Var;
        lc9Var2.setAdapter(p30Var);
        uub.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        byte b2 = 8;
        this.x.setVisibility(8);
        this.x.setText(of6.M0(2131747898, null));
        this.S.addView(this.x, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new d12((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, sye.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.U.setTranslationY(ol.M(48.0f));
        this.S.addView(this.U, sye.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        uub.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(ol.M(48.0f));
        this.S.addView(this.O, sye.e(-1, 48, 83));
        this.O.setOnTouchListener(new d12((byte) 19));
        nw3 nw3Var = this.P;
        if (nw3Var != null) {
            nw3Var.q();
        }
        this.P = new nw3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(yg7.s1(xgc.t0).H0())});
        this.P.setHint(of6.M0(2131754447, null));
        zv3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        z56 z56Var = new z56((byte) 7, context, this);
        this.Q = z56Var;
        z56Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, sye.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(wtb.h0(ol.M(56.0f), wtb.w0(null, wtb.S5, false), wtb.w0(null, wtb.T5, false)));
        this.R.setImageResource(R.drawable.attach_send);
        this.R.setImportantForAccessibility(2);
        uub.s(this.R, wtb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new fj(b2));
        this.Q.addView(this.R, sye.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new nv7(this, b));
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
        this.S.addView(this.T, sye.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.X9));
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
        lc9 lc9Var = this.r;
        if (lc9Var != null) {
            lc9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        hx4 a = hx4.a();
        ArrayList arrayList2 = a.c;
        ex4 ex4Var = this.f;
        if (!arrayList2.contains(ex4Var)) {
            arrayList2.add(ex4Var);
        }
        dx4 dx4Var = a.d;
        rc8 rc8Var = new rc8(this, 0 == true ? 1 : 0);
        qp qpVar = this.e;
        qpVar.q(dx4Var, rc8Var);
        if (((dx4) qpVar.b) != null) {
            byte b = this.E;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.F) ? (ArrayList) qpVar.e : (ArrayList) qpVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        ds7.f(this.currentAccount).b(this, ds7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        nw3 nw3Var = this.P;
        if (nw3Var != null) {
            nw3Var.q();
        }
        hx4.a().c(this.f);
        ds7.f(this.currentAccount).n(this, ds7.s);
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
        lc9 lc9Var = this.r;
        if (lc9Var != null) {
            lc9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }
}
