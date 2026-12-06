// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class yn9 extends e implements ut7 {
    public j5c A0;
    public w44 B0;
    public boolean C0;
    public boolean D0;
    public RectF E;
    public int E0;
    public boolean F;
    public int F0;
    public final int[] G;
    public int G0;
    public int[] H;
    public boolean H0;
    public int[] I;
    public ln9 I0;
    public float J;
    public int J0;
    public gw1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public mn9 O0;
    public sn9 P;
    public kb7 P0;
    public op9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public en9 S0;
    public FrameLayout T;
    public int T0;
    public ImageView U;
    public int U0;
    public LinearLayout V;
    public int V0;
    public ImageView W;
    public boolean W0;
    public ImageView X;
    public int X0;
    public FrameLayout Y;
    public int Y0;
    public FrameLayout Z;
    public int Z0;
    public final Editable a;
    public FrameLayout a0;
    public boolean a1;
    public final TL_iv.RichMessage b;
    public LinearLayout b0;
    public int c;
    public o02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public cc4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public gwb i0;
    public LinearLayout j0;
    public tn9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public un9 q0;
    public k97 r;
    public un9 r0;
    public tb2 s;
    public un9 s0;
    public un9 t0;
    public un9 u0;
    public un9 v0;
    public ts1 w;
    public FrameLayout w0;
    public final Rect x;
    public g99 x0;
    public lm0 y;
    public sy5 y0;
    public hk3 z0;

    public yn9(Editable editable) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new hn9(this, (byte) 0);
        this.a = editable;
    }

    public static String d0(int i) {
        if (i == 1) {
            return fg6.M0(2131754849, null);
        }
        if (i == 2) {
            return fg6.M0(2131754855, null);
        }
        if (i == 4) {
            return fg6.M0(2131754850, null);
        }
        if (i == 7) {
            return fg6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return fg6.M0(2131754864, null);
    }

    public static String f0(int i) {
        if (i == 1) {
            return fg6.M0(2131753657, null);
        }
        if (i == 2) {
            return fg6.M0(2131748834, null);
        }
        if (i == 16) {
            return fg6.M0(2131743486, null);
        }
        if (i == 8) {
            return fg6.M0(2131744032, null);
        }
        if (i == 256) {
            return fg6.M0(2131744861, null);
        }
        if (i == 4) {
            return fg6.M0(2131748094, null);
        }
        if (i == 65536) {
            return fg6.M0(2131749050, null);
        }
        if (i == 16384) {
            return fg6.M0(2131744020, null);
        }
        if (i == 32768) {
            return fg6.M0(2131743922, null);
        }
        return null;
    }

    public static void r0(nvb nvbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final byte b = 1;
        final byte b2 = 0;
        final qy0 h = to9.h(1, nvbVar, context, false);
        LinearLayout j = to9.j(context, 1);
        h.N = j;
        ImageView k = xg4.k(context, R.drawable.large_article);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = ul.M(80.0f);
        int i = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        k.setBackground(K);
        qwb.j(k, K, M2, null, nvbVar);
        j.addView(k, n0f.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        int i2 = svb.G6;
        qwb.X(textView, i2, nvbVar);
        TextView m = er8.m(j, textView, n0f.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(ul.U2(fg6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        qwb.X(m, i2, nvbVar);
        j.addView(m, n0f.t(-1, -2, 49, 25, 11, 25, 0));
        g61 i3 = pvb.i(24, nvbVar, context, true);
        i3.setText(fg6.M0(2131754028, null));
        j.addView(i3, n0f.t(-1, 48, 49, 14, 31, 14, 0));
        g61 i4 = pvb.i(24, nvbVar, context, false);
        i4.setText(fg6.M0(2131754029, null));
        j.addView(i4, n0f.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i3.setOnClickListener(new View.OnClickListener() { // from class: in9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                Runnable runnable3 = runnable2;
                qy0 qy0Var = h;
                switch (b3) {
                    case 0:
                        qy0Var.dismiss();
                        runnable3.run();
                        break;
                    default:
                        qy0Var.dismiss();
                        runnable3.run();
                        break;
                }
            }
        });
        i4.setOnClickListener(new View.OnClickListener() { // from class: in9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                Runnable runnable3 = runnable;
                qy0 qy0Var = h;
                switch (b3) {
                    case 0:
                        qy0Var.dismiss();
                        runnable3.run();
                        break;
                    default:
                        qy0Var.dismiss();
                        runnable3.run();
                        break;
                }
            }
        });
    }

    public final void A0() {
        this.s.getLocationInWindow(this.G);
        if (this.E == null) {
            this.E = new RectF();
        }
        RectF rectF = new RectF(this.y.getBounds());
        this.E = rectF;
        rectF.offset(r1[0], r1[1]);
        int[] iArr = this.H;
        if (iArr == null) {
            iArr = new int[2];
            this.H = iArr;
        }
        this.w.getLocationInWindow(iArr);
        int[] iArr2 = this.I;
        if (iArr2 == null) {
            iArr2 = new int[2];
            this.I = iArr2;
        }
        iArr2[0] = this.Q.getPaddingLeft();
        this.I[1] = this.Q.getPaddingTop();
        this.I[0] = (int) (r0[0] - (this.w.F0.getX() - ul.M(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0() {
        ql0 T2;
        int i;
        int size;
        int i2;
        ttb textSelectionHelper = this.Q.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            T2 = this.Q.T2();
        } else {
            int i3 = textSelectionHelper.p0;
            T2 = i3 == textSelectionHelper.s0 ? this.Q.H4(i3) : null;
        }
        if (this.Q.U2() == null) {
            if (T2 != null) {
                if (!T2.a() && !T2.b() && !T2.c()) {
                    TL_iv.PageBlock pageBlock = T2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockDivider) {
                                i = 8;
                            } else if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
                                i = 1;
                            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow)) {
                                i = 3;
                            } else if ((pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                                i = 5;
                            } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                                i = 6;
                            } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i = 7;
                            }
                            ArrayList arrayList = this.g0;
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                un9 un9Var = (un9) obj;
                                int intValue = ((Integer) un9Var.getTag()).intValue();
                                un9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    un9Var.setEnabled(true);
                                    if (T2 == null) {
                                        un9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = T2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            un9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            un9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            un9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            un9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            un9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            un9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            un9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            un9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            un9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            un9Var.e(R.drawable.iv_footer);
                                        } else {
                                            un9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (T2.a()) {
                                            un9Var.e(R.drawable.iv_todo);
                                        } else if (T2.c()) {
                                            un9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            un9Var.a();
                                        }
                                    } else if (i == 8) {
                                        un9Var.e(R.drawable.iv_details);
                                    } else {
                                        un9Var.a();
                                    }
                                } else {
                                    un9Var.setEnabled(i != 4);
                                    un9Var.a();
                                }
                            }
                        }
                    }
                }
                i = 2;
                ArrayList arrayList2 = this.g0;
                size = arrayList2.size();
                i2 = 0;
                while (i2 < size) {
                }
            }
            i = 0;
            ArrayList arrayList22 = this.g0;
            size = arrayList22.size();
            i2 = 0;
            while (i2 < size) {
            }
        }
        i = 4;
        ArrayList arrayList222 = this.g0;
        size = arrayList222.size();
        i2 = 0;
        while (i2 < size) {
        }
    }

    public final void C0(int i, boolean z) {
        if (this.L0 == i) {
            return;
        }
        this.L0 = i;
        LinearLayout linearLayout = this.b0;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = this.b0.animate().alpha(this.L0 == 0 ? 1.0f : 0.0f).scaleX(this.L0 == 0 ? 1.0f : 0.8f).scaleY(this.L0 == 0 ? 1.0f : 0.8f).translationY(this.L0 == 0 ? 0.0f : ul.M(30.0f)).setDuration(420L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).withEndAction(new hn9(this, (byte) 1)).start();
            this.i0.setVisibility(0);
            this.i0.animate().alpha(this.L0 == 1 ? 1.0f : 0.0f).scaleX(this.L0 == 1 ? 1.0f : 0.8f).scaleY(this.L0 == 1 ? 1.0f : 0.8f).translationY(this.L0 == 1 ? 0.0f : ul.M(30.0f)).setDuration(420L).setInterpolator(n63Var).withEndAction(new hn9(this, (byte) 2)).start();
            this.w0.setVisibility(0);
            this.w0.animate().alpha(this.L0 == 2 ? 1.0f : 0.0f).scaleX(this.L0 == 2 ? 1.0f : 0.8f).scaleY(this.L0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(n63Var).withEndAction(new hn9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.b0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.b0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.b0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.b0.setTranslationY(i == 0 ? 0.0f : ul.M(30.0f));
        this.i0.setVisibility(i == 1 ? 0 : 8);
        this.i0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.i0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.i0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.i0.setTranslationY(i == 1 ? 0.0f : ul.M(30.0f));
        this.w0.setVisibility(i != 2 ? 8 : 0);
        this.w0.setAlpha(i == 2 ? 1.0f : 0.0f);
        this.w0.setScaleX(i == 2 ? 1.0f : 0.8f);
        this.w0.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public final void D0() {
        boolean z;
        boolean z2;
        int max;
        int max2;
        ttb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        un9 un9Var = this.v0;
        boolean z3 = false;
        if (un9Var != null) {
            op9 op9Var = this.Q;
            int[] K4 = op9Var.K4();
            un9Var.setSelected(K4 != null && op9Var.K3(K4[0], K4[1]));
        }
        boolean O3 = this.Q.O3();
        op9 op9Var2 = this.Q;
        if (O3) {
            ttb textSelectionHelper2 = op9Var2.getTextSelectionHelper();
            int i = textSelectionHelper2.p0;
            int i2 = textSelectionHelper2.q0;
            int i3 = textSelectionHelper2.t0;
            int i4 = textSelectionHelper2.r0;
            int i5 = textSelectionHelper2.u0;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                un9 un9Var2 = (un9) obj;
                un9Var2.setSelected(this.Q.N3(((Integer) un9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            en9 X4 = z4 ? this.Q.X4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = X4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), X4.length()));
            un9 un9Var3 = this.r0;
            if (un9Var3 != null) {
                un9Var3.setSelected(X4 != null && max3 < max4 && mt9.h(X4.getText(), max3, max4));
            }
            un9 un9Var4 = this.t0;
            if (un9Var4 != null) {
                if (X4 != null && max3 < max4 && mt9.g(X4.getText(), max3, max4)) {
                    z3 = true;
                }
                un9Var4.setSelected(z3);
            }
            x0(true);
            y0(z4, this.Q.n2());
            return;
        }
        if (op9Var2.z3()) {
            ttb textSelectionHelper3 = this.Q.getTextSelectionHelper();
            en9 v2 = this.Q.v2(textSelectionHelper3.p0);
            int i7 = textSelectionHelper3.r0;
            int i8 = textSelectionHelper3.u0;
            if (v2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i7, i8), v2.length()));
                max2 = Math.max(0, Math.min(Math.max(i7, i8), v2.length()));
            }
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                un9 un9Var5 = (un9) obj2;
                un9Var5.setSelected((v2 == null || max >= max2 || (v2.c(max, max2) & ((Integer) un9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            un9 un9Var6 = this.r0;
            if (un9Var6 != null) {
                un9Var6.setSelected(v2 != null && max < max2 && mt9.h(v2.getText(), max, max2));
            }
            un9 un9Var7 = this.t0;
            if (un9Var7 != null) {
                if (v2 != null && max < max2 && mt9.g(v2.getText(), max, max2)) {
                    z3 = true;
                }
                un9Var7.setSelected(z3);
            }
            x0(true);
            y0(true, this.Q.n2());
            return;
        }
        int i10 = textSelectionHelper.p0;
        int i11 = textSelectionHelper.s0;
        int i12 = textSelectionHelper.r0;
        int i13 = textSelectionHelper.u0;
        boolean z5 = i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.Q.y4.size();
        int size3 = arrayList.size();
        int i14 = 0;
        while (i14 < size3) {
            int i15 = i14 + 1;
            un9 un9Var8 = (un9) arrayList.get(i14);
            un9Var8.setSelected(z5 && this.Q.M3(((Integer) un9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        x0(!this.Q.L3());
        un9 un9Var9 = this.r0;
        if (un9Var9 != null) {
            if (z5) {
                Editable Q4 = this.Q.Q4(i10, i12, i11, i13);
                if (Q4 == null ? false : mt9.h(Q4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    un9Var9.setSelected(z2);
                }
            }
            z2 = false;
            un9Var9.setSelected(z2);
        }
        un9 un9Var10 = this.t0;
        if (un9Var10 != null) {
            if (z5) {
                Editable Q42 = this.Q.Q4(i10, i12, i11, i13);
                if (Q42 == null ? false : mt9.g(Q42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    un9Var10.setSelected(z);
                }
            }
            z = false;
            un9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        y0(z3, this.Q.n2());
    }

    public final void E0() {
        boolean t2 = this.Q.t2();
        co9 co9Var = this.Q.S3;
        boolean z = (co9Var == null || co9Var.c.isEmpty()) ? false : true;
        ImageView imageView = this.W;
        if (imageView != null) {
            imageView.setEnabled(t2);
            this.W.setAlpha(t2 ? 1.0f : 0.35f);
        }
        ImageView imageView2 = this.X;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
            this.X.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void F0() {
        int i = 0;
        boolean z = (qh7.s1(this.currentAccount).E4() || uic.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((un9) obj).setPremiumLocked(z);
        }
    }

    public final void G0() {
        if (this.z0 == null) {
            return;
        }
        boolean P3 = this.Q.P3();
        this.z0.setEnabled(P3);
        er8.s(this.z0.animate(), P3 ? 1.0f : 0.5f, 150L);
    }

    public final un9 Z(int i, int i2, boolean z) {
        un9 un9Var = new un9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            un9Var.d();
            this.O.add(un9Var);
        }
        un9Var.setTag(Integer.valueOf(i2));
        un9Var.setContentDescription(d0(i2));
        this.g0.add(un9Var);
        LinearLayout linearLayout = this.f0;
        linearLayout.addView(un9Var, n0f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return un9Var;
    }

    public final void a0(Context context, int i, int i2, boolean z) {
        un9 un9Var = new un9(i, getResourceProvider(), context);
        if (z) {
            un9Var.d();
            this.O.add(un9Var);
        }
        un9Var.setTag(Integer.valueOf(i2));
        un9Var.setContentDescription(f0(i2));
        un9Var.setOnClickListener(new w0(this, i2, (byte) 24));
        this.m0.add(un9Var);
        LinearLayout linearLayout = this.j0;
        linearLayout.addView(un9Var, n0f.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    public final void b0(boolean z) {
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R0, z ? 1.0f : 0.0f);
        this.Q0 = ofFloat;
        ofFloat.addUpdateListener(new jn9(this, (byte) 1));
        this.Q0.setInterpolator(n63.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void c0() {
        FrameLayout.LayoutParams layoutParams;
        w44 w44Var = this.B0;
        if (w44Var == null || (layoutParams = (FrameLayout.LayoutParams) w44Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.P == null ? g0() : Math.max(g0(), ((r2.getMeasuredHeight() - this.P.getPaddingTop()) - ul.M(240.0f)) - this.U0)) - r1) * this.R0) + g0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.B0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.O;
        arrayList.clear();
        this.P = new sn9(this, context);
        byte b2 = 1;
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = qh7.d1().getInt("kbd_height", ul.M(200.0f));
        this.G0 = qh7.d1().getInt("kbd_height_land3", ul.M(200.0f));
        ln9 ln9Var = new ln9();
        this.I0 = ln9Var;
        this.P.r.add(ln9Var);
        op9 op9Var = new op9(context, this.currentAccount, getResourceProvider(), new n59((Object) this, (byte) 6));
        this.Q = op9Var;
        op9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, n0f.e(-1, -1, yt7.D1));
        this.P.addView(this.Q.getOverlayView(), n0f.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            op9 op9Var2 = this.Q;
            ArrayList arrayList2 = op9Var2.u3;
            op9Var2.t3 = richMessage;
            op9.Z2(arrayList2, richMessage.blocks, op9Var2.v3);
            op9Var2.Z3();
            for (int i = 0; i < arrayList2.size(); i++) {
                op9Var2.D4((ql0) arrayList2.get(i));
            }
            op9Var2.h3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                op9 op9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = op9Var3.v3;
                ArrayList arrayList3 = op9Var3.u3;
                if (!TextUtils.isEmpty(charSequence)) {
                    op9.Z2(arrayList3, tq9.b(charSequence), hashMap);
                }
                arrayList3.addAll(op9Var3.E4(vp9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    op9.Z2(arrayList3, tq9.b(charSequence2), hashMap);
                }
                op9Var3.Z3();
                op9Var3.h3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        co9 co9Var = this.Q.S3;
        if (co9Var != null) {
            co9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = svb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), svb.r1(0.0f, getThemedColor(i2))}));
        this.P.addView(this.R, n0f.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{svb.r1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.P.addView(this.S, n0f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, n0f.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = svb.i6;
        imageView3.setBackground(new xn9(svb.Z(themedColor, svb.v(themedColor2, getThemedColor(i3)), ul.M(22.0f), ul.M(22.0f))));
        ImageView imageView4 = this.U;
        int i4 = svb.G6;
        nvb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView4, i4, resourceProvider, mode);
        b7f.a(this.U);
        this.U.setContentDescription(fg6.M0(2131754874, null));
        this.U.setOnClickListener(new gn9(this, (byte) 2));
        this.T.addView(this.U, n0f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i2))));
        this.T.addView(this.V, n0f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.W.setScaleType(scaleType);
        qwb.R(this.W, svb.f0(getThemedColor(i3), 1, -1), null, qwb.M(i3), getResourceProvider());
        qwb.s(this.W, i4, getResourceProvider(), mode);
        b7f.a(this.W);
        this.W.setContentDescription(fg6.M0(2131743484, null));
        this.W.setOnClickListener(new gn9(this, (byte) 3));
        this.V.addView(this.W, n0f.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.X.setScaleType(scaleType);
        qwb.R(this.X, svb.f0(getThemedColor(i3), 1, -1), null, qwb.M(i3), getResourceProvider());
        qwb.s(this.X, i4, getResourceProvider(), mode);
        b7f.a(this.X);
        this.X.setContentDescription(fg6.M0(2131746017, null));
        this.X.setOnClickListener(new gn9(this, (byte) 4));
        this.V.addView(this.X, n0f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, n0f.e(-1, yt7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, n0f.e(-1, yt7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.a0.addView(this.b0, n0f.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new rc(context));
        this.d0.setScaleType(scaleType);
        qwb.s(this.d0, i4, getResourceProvider(), mode);
        this.d0.setBackground(new xn9(svb.Z(getThemedColor(i2), svb.v(getThemedColor(i2), getThemedColor(i3)), ul.M(22.0f), ul.M(22.0f))));
        this.b0.addView(this.d0, n0f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        b7f.a(this.d0);
        this.d0.setContentDescription(fg6.M0(2131755003, null));
        this.d0.setOnClickListener(new gn9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, n0f.e(-2, 44, 81));
        cc4 cc4Var = new cc4(context, (byte) 1);
        this.e0 = cc4Var;
        cc4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new mj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, n0f.c(-1.0f, -1));
        o02 o02Var = new o02(context, 24);
        this.c0 = o02Var;
        o02Var.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
        qwb.s(this.c0, i4, getResourceProvider(), mode);
        qwb.R(this.c0, svb.Z(getThemedColor(i2), getThemedColor(i3), ul.M(20.0f), ul.M(20.0f)), qwb.M(i2), qwb.M(i3), getResourceProvider());
        this.c0.j(m02.e, false);
        this.f0.addView(this.c0, n0f.r(38, 38, 16));
        b7f.a(this.c0);
        this.c0.setContentDescription(fg6.M0(2131754880, null));
        this.c0.setOnClickListener(new gn9(this, (byte) 6));
        byte b3 = 7;
        Z(R.drawable.iv_text, 1, false).setOnClickListener(new x39(this, context, b3));
        Z(R.drawable.iv_lists, 2, true).setOnClickListener(new gn9(this, b3));
        Z(R.drawable.iv_table, 4, true).setOnClickListener(new gn9(this, (byte) 8));
        Z(R.drawable.iv_math, 7, true).setOnClickListener(new gn9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.h0.setScaleType(scaleType);
        qwb.s(this.h0, i4, getResourceProvider(), mode);
        qwb.R(this.h0, svb.Z(getThemedColor(i2), getThemedColor(i3), ul.M(20.0f), ul.M(20.0f)), qwb.M(i2), qwb.M(i3), getResourceProvider());
        this.f0.addView(this.h0, n0f.t(38, 38, 16, 2, 0, 0, 0));
        b7f.a(this.h0);
        this.h0.setContentDescription(fg6.M0(2131754917, null));
        this.h0.setOnClickListener(new gn9(this, (byte) 11));
        this.b0.addView(frameLayout5, n0f.l(1.0f, 0, 44));
        gwb gwbVar = new gwb((byte) 13, context, this);
        this.i0 = gwbVar;
        gwbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.Z.addView(this.i0, n0f.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.Z.addView(this.w0, n0f.e(80, 60, 81));
        g99 g99Var = new g99(context);
        this.x0 = g99Var;
        g99Var.f(R.raw.group_pip_delete_icon, ul.M(16.0f), ul.M(16.0f), null);
        d99 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.x0.setScaleType(scaleType);
        qwb.s(this.x0, i4, getResourceProvider(), mode);
        this.x0.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i2))));
        this.w0.addView(this.x0, n0f.e(-1, -1, yt7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i2))));
        this.i0.addView(frameLayout8, n0f.c(44.0f, -2));
        tn9 tn9Var = new tn9(this, context);
        this.k0 = tn9Var;
        tn9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        byte b4 = 14;
        this.k0.setOutlineProvider(new mj(b4));
        frameLayout8.addView(this.k0, n0f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        a0(context, R.drawable.formatting_bold, 1, false);
        a0(context, R.drawable.formatting_italic, 2, false);
        a0(context, R.drawable.formatting_underline, 16, false);
        a0(context, R.drawable.formatting_strikethrough, 8, false);
        a0(context, R.drawable.formatting_spoiler, 256, false);
        a0(context, R.drawable.iv_code, 4, false);
        a0(context, R.drawable.formatting_marked, 65536, true);
        a0(context, R.drawable.iv_sub, TLObject.FLAG_14, true);
        a0(context, R.drawable.iv_super, 32768, true);
        un9 un9Var = new un9(R.drawable.iv_quote, getResourceProvider(), context);
        this.v0 = un9Var;
        un9Var.setContentDescription(fg6.M0(2131746115, null));
        this.v0.setOnClickListener(new gn9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        linearLayout5.addView(this.v0, n0f.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        un9 un9Var2 = new un9(R.drawable.iv_button, getResourceProvider(), context);
        this.s0 = un9Var2;
        un9Var2.setContentDescription(fg6.M0(2131745683, null));
        this.s0.setOnClickListener(new gn9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        linearLayout6.addView(this.s0, n0f.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        this.o0.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.o0, n0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        un9 un9Var3 = new un9(R.drawable.media_link_24, getResourceProvider(), context);
        this.r0 = un9Var3;
        un9Var3.setContentDescription(fg6.M0(2131751702, null));
        this.r0.setOnClickListener(new gn9(this, b4));
        this.o0.addView(this.r0, n0f.r(38, 38, 16));
        un9 un9Var4 = new un9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.t0 = un9Var4;
        un9Var4.setContentDescription(fg6.M0(2131754857, null));
        this.t0.setOnClickListener(new gn9(this, (byte) 15));
        this.o0.addView(this.t0, n0f.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        this.p0.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.p0, n0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        un9 un9Var5 = new un9(R.drawable.iv_math, getResourceProvider(), context);
        this.u0 = un9Var5;
        un9Var5.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(fg6.M0(2131754859, null));
        this.u0.setOnClickListener(new gn9(this, (byte) 16));
        this.p0.addView(this.u0, n0f.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        this.n0.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.n0, 0, n0f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        un9 un9Var6 = new un9(0, getResourceProvider(), context);
        this.q0 = un9Var6;
        un9Var6.setImageDrawable(new rc(context));
        this.q0.setContentDescription(fg6.M0(2131755003, null));
        this.q0.setOnClickListener(new gn9(this, b));
        this.n0.addView(this.q0, n0f.r(38, 38, 16));
        hk3 hk3Var = new hk3(this, context, this.r != null ? R.drawable.input_done : i0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.z0 = hk3Var;
        hk3Var.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(svb.Pe))));
        b7f.a(this.z0);
        this.b0.addView(this.z0, n0f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(fg6.M0(2131745313, null));
        this.z0.setOnClickListener(new gn9(this, b2));
        this.z0.setOnLongClickListener(new rt(this, (byte) 13));
        hk3 hk3Var2 = this.z0;
        if (hk3Var2 != null) {
            hk3Var2.setLocked(j0());
        }
        this.P.setPadding(0, ul.m, 0, 0);
        e0();
        C0(0, false);
        E0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new i92(this, (byte) 2));
        F0();
        if (this.e) {
            this.Q.F2();
            this.e = false;
        }
        sn9 sn9Var = this.P;
        this.fragmentView = sn9Var;
        return sn9Var;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.k5) {
            hk3 hk3Var = this.z0;
            if (hk3Var != null) {
                hk3Var.setLocked(j0());
            }
            F0();
        }
    }

    public final void e0() {
        FrameLayout.LayoutParams layoutParams;
        w44 w44Var = this.B0;
        if (w44Var != null && (layoutParams = (FrameLayout.LayoutParams) w44Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        c0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, ul.M(60.0f), 0, ul.M(110.0f) + max);
        op9 op9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        op9Var.X3 = i3;
        op9Var.Y3 = i4;
        op9Var.Z3 = i5;
        this.Z.setTranslationY(-max);
        this.S.setTranslationY(r0 + this.U0);
    }

    public final int g0() {
        Point point = ul.q;
        int i = point.x > point.y ? this.G0 : this.F0;
        return i <= 0 ? ul.M(200.0f) : i;
    }

    public final void h0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            w44 w44Var = this.B0;
            if (w44Var != null) {
                w44Var.s(false);
                this.B0.z();
            }
        }
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        this.R0 = 0.0f;
        this.S0 = null;
        w44 w44Var2 = this.B0;
        if (w44Var2 != null) {
            w44Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            e0();
        }
        o02 o02Var = this.c0;
        if (o02Var != null) {
            o02Var.j(m02.e, z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        gw1 gw1Var;
        return this.r == null && (gw1Var = this.K) != null && gw1Var.W7();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        op9 op9Var = this.Q;
        if (op9Var == null || !op9Var.w3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final boolean j0() {
        if (qh7.s1(this.currentAccount).E4() || uic.h(this.currentAccount).p()) {
            return false;
        }
        op9 op9Var = this.Q;
        return tq9.d(op9Var.u3, op9Var.v3);
    }

    public final void k0(Context context, View view) {
        sy5 sy5Var = this.y0;
        if (sy5Var != null) {
            sy5Var.v();
            this.y0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (qh7.s1(this.currentAccount).E4() || uic.h(this.currentAccount).p()) ? false : true;
        final ql0 T2 = this.Q.T2();
        final sy5 L = sy5.L(this, view);
        L.h0 = true;
        sy5 M = L.M();
        byte b3 = 10;
        M.b(R.drawable.ic_ab_back, fg6.M0(2131753741, null), new uo1(L, b3), false);
        M.k();
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, fg6.M0(2131754015, null), new Runnable(this) { // from class: kn9
            public final /* synthetic */ yn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b4) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        break;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        break;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        break;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        break;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        break;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        final byte b4 = 2;
        M.B().a.setTextSize(1, fma.R0 + 2);
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, fg6.M0(2131754014, null), new Runnable(this) { // from class: kn9
            public final /* synthetic */ yn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b2;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b42) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        break;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        break;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        break;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        break;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        break;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0 + 1);
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, fg6.M0(2131754013, null), new Runnable(this) { // from class: kn9
            public final /* synthetic */ yn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b42) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        break;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        break;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        break;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        break;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        break;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0);
        final byte b5 = 3;
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, fg6.M0(2131754012, null), new Runnable(this) { // from class: kn9
            public final /* synthetic */ yn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b5;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b42) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        break;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        break;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        break;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        break;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        break;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0 - 1);
        final byte b6 = 4;
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, fg6.M0(2131754011, null), new Runnable(this) { // from class: kn9
            public final /* synthetic */ yn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b6;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b42) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        break;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        break;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        break;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        break;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        break;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0 - 2);
        final byte b7 = 5;
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, fg6.M0(2131754010, null), new Runnable(this) { // from class: kn9
            public final /* synthetic */ yn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b7;
                sy5 sy5Var2 = L;
                ql0 ql0Var = T2;
                yn9 yn9Var = this.b;
                switch (b42) {
                    case 0:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading1());
                        sy5Var2.v();
                        break;
                    case 1:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading2());
                        sy5Var2.v();
                        break;
                    case 2:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading3());
                        sy5Var2.v();
                        break;
                    case 3:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading4());
                        sy5Var2.v();
                        break;
                    case 4:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading5());
                        sy5Var2.v();
                        break;
                    default:
                        yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockHeading6());
                        sy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fma.R0 - 3);
        boolean z2 = T2 != null && op9.F3(T2.b);
        wn9 wn9Var = new wn9(context, R.drawable.iv_h);
        wn9Var.a(z);
        int i = svb.G8;
        wn9Var.d = i;
        L.i(z2, 0, wn9Var, fg6.M0(2131754016, null), new f20(L, M, b3));
        L.B().a.setTypeface(ul.o());
        L.B().setPadding(ul.M(fg6.a0 ? 18.0f : 9.0f), 0, ul.M(fg6.a0 ? 9.0f : 18.0f), 0);
        L.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, fg6.M0(2131753973, null), new fn9(this, T2, b6));
        L.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, fg6.M0(2131753981, null), new fn9(this, T2, (byte) 5));
        boolean z3 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
        wn9 wn9Var2 = new wn9(context, R.drawable.iv_pullquote);
        wn9Var2.a(z);
        wn9Var2.d = i;
        L.i(z3, 0, wn9Var2, fg6.M0(2131753982, null), new fn9(this, T2, b2));
        L.B().setPadding(ul.M(fg6.a0 ? 18.0f : 9.0f), 0, ul.M(fg6.a0 ? 9.0f : 18.0f), 0);
        L.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, fg6.M0(2131754040, null), new fn9(this, T2, b4));
        boolean z4 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
        wn9 wn9Var3 = new wn9(context, R.drawable.iv_footer);
        wn9Var3.a(z);
        wn9Var3.d = i;
        L.i(z4, 0, wn9Var3, fg6.M0(2131754017, null), new fn9(this, T2, b5));
        L.B().setPadding(ul.M(fg6.a0 ? 18.0f : 9.0f), 0, ul.M(fg6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.y0 = L;
    }

    public final void l0() {
        cp9 cp9Var = this.Q.w3;
        if (cp9Var != null && cp9Var.w()) {
            o0();
        } else {
            new xl9(this.currentAccount, getResourceProvider(), new cn7(this, (byte) 28), getParentActivity()).show();
        }
    }

    public final void m0(k97 k97Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, k97 k97Var2, k97 k97Var3, vv1 vv1Var, boolean z, int i, int i2, gca gcaVar, long j2) {
        int i3 = this.currentAccount;
        if (k97Var == null) {
            vea.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, k97Var2, k97Var3, vv1Var, z, i, i2, gcaVar, 0L, j2, 0L);
            return;
        }
        k5 a = k5.a(i3);
        gw1 gw1Var = this.K;
        ar3 ar3Var = vea.J;
        if (arrayList.isEmpty()) {
            return;
        }
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        int i4 = 0;
        richMessage.rtl = false;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
            if (pageBlock != null) {
                richMessage.blocks.add(pageBlock);
            }
        }
        if (richMessage.blocks.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            richMessage.photos.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            richMessage.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<TL_iv.PageBlock> arrayList5 = richMessage.blocks;
        int size2 = arrayList5.size();
        while (i4 < size2) {
            TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
            i4++;
            vea.j(pageBlock2, identityHashMap);
        }
        vea.B(a.a).u(k97Var, richMessage, arrayList4, gw1Var, false);
    }

    public final /* synthetic */ void n0() {
        if (uic.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new tr8((e) this, 43, true));
    }

    public final void o0() {
        fp9 j2 = this.Q.j2();
        if (j2 != null) {
            TL_iv.RichMessage a = j2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new og2(j2, (byte) 20);
            b1Var.show();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                op9 op9Var = this.Q;
                Uri data = intent.getData();
                if (data == null) {
                    op9Var.getClass();
                    return;
                } else {
                    if (op9Var.getContext() != null) {
                        Utilities.e.b(new si9(op9Var, data, (byte) 5));
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                this.Q.g2(intent.getData());
                return;
            }
        }
        super.onActivityResultFragment(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.D0;
        if (z2) {
            if (z2) {
                this.D0 = false;
                w44 w44Var = this.B0;
                if (w44Var != null) {
                    w44Var.s(false);
                    this.B0.z();
                }
                b0(false);
                return false;
            }
        } else {
            if (this.C0) {
                h0(true);
                return false;
            }
            if (!this.Q.I2()) {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!z && !this.W0) {
            s0();
            this.W0 = true;
        }
        if (ul.Q1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        tb2 tb2Var = this.s;
        this.y = tb2Var.r;
        byte b = 0;
        tb2Var.e = false;
        tb2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.p2.setVisibility(4);
        A0();
        float f = z ? 0.0f : 1.0f;
        this.J = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.F = true;
        this.P.invalidate();
        ofFloat.addUpdateListener(new jn9(this, b));
        ofFloat.addListener(new li8((Object) this, (Object) runnable, (byte) 10));
        FrameLayout frameLayout = this.T;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.T;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -ul.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property2, ul.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<op9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.T;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -ul.M(16.0f)), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property4, ul.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<op9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(n63.h);
        this.P.post(new st(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.k5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ln9 ln9Var;
        yt7.f(this.currentAccount).n(this, yt7.k5);
        if (!this.W0) {
            s0();
            this.W0 = true;
        }
        mn9 mn9Var = this.O0;
        if (mn9Var != null) {
            this.O0 = null;
            ul.e3(mn9Var);
        }
        kb7 kb7Var = this.P0;
        if (kb7Var != null) {
            kb7Var.g();
            this.P0 = null;
        }
        op9 op9Var = this.Q;
        if (op9Var != null) {
            op9Var.J2();
        }
        j5c j5cVar = this.A0;
        if (j5cVar != null) {
            j5cVar.a();
        }
        super.onFragmentDestroy();
        w44 w44Var = this.B0;
        if (w44Var != null) {
            w44Var.A();
        }
        sn9 sn9Var = this.P;
        if (sn9Var == null || (ln9Var = this.I0) == null) {
            return;
        }
        sn9Var.r.remove(ln9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = ul.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final zad onInsetsInternal(View view, zad zadVar) {
        sy5 sy5Var;
        uu5 f = zadVar.a.f(3);
        int i = zadVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z = this.H0;
        boolean z2 = i2 > ul.M(20.0f);
        this.H0 = z2;
        if (z2 && i2 > ul.M(50.0f) && !ul.E && !ul.Q1()) {
            Point point = ul.q;
            if (point.x > point.y) {
                this.G0 = i2;
                qh7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                qh7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z && this.C0 && !this.D0) {
            h0(false);
        }
        if (!this.H0 && z && (sy5Var = this.y0) != null) {
            sy5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return zad.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = svb.d6;
            int themedColor = getThemedColor(i);
            int i2 = svb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = svb.Pe;
            int themedColor3 = getThemedColor(i3);
            if (this.a1 && themedColor == this.X0 && themedColor2 == this.Y0 && themedColor3 == this.Z0) {
                return;
            }
            this.a1 = true;
            this.X0 = themedColor;
            this.Y0 = themedColor2;
            this.Z0 = themedColor3;
            View view = this.R;
            if (view != null) {
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), svb.r1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.S;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.U;
            if (imageView != null) {
                imageView.setBackground(new xn9(svb.Z(getThemedColor(i), svb.v(getThemedColor(i), getThemedColor(i2)), ul.M(22.0f), ul.M(22.0f))));
            }
            LinearLayout linearLayout = this.V;
            if (linearLayout != null) {
                linearLayout.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.d0;
            if (imageView2 != null) {
                imageView2.setBackground(new xn9(svb.Z(getThemedColor(i), svb.v(getThemedColor(i), getThemedColor(i2)), ul.M(22.0f), ul.M(22.0f))));
            }
            g99 g99Var = this.x0;
            if (g99Var != null) {
                g99Var.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.o0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.p0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.n0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i))));
            }
            hk3 hk3Var = this.z0;
            if (hk3Var != null) {
                hk3Var.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        op9 op9Var;
        int i;
        op9 op9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (op9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (op9Var2.b2(i, i2)) {
                return;
            }
            op9Var2.post(new mo9(op9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (op9Var = this.Q) == null || op9Var.d3()) {
            return;
        }
        op9Var.post(new g92(op9Var, (byte) 5));
    }

    public final boolean p0(View view) {
        gw1 gw1Var = this.K;
        if (gw1Var != null && this.r == null && !gw1Var.W7() && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                G0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> c3 = this.Q.c3();
            if (!c3.isEmpty()) {
                kb7 kb7Var = this.P0;
                if (kb7Var != null) {
                    kb7Var.f(false);
                    this.P0 = null;
                }
                kb7 kb7Var2 = new kb7(getParentActivity(), getResourceProvider());
                this.P0 = kb7Var2;
                byte b = 5;
                kb7Var2.setOnDismissListener(new yg8(this, b));
                long a = this.K.a();
                k97 k97Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = qh7.s1(this.currentAccount).y1(a);
                tL_message.from_id = qh7.s1(this.currentAccount).y1(uic.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = c3;
                richMessage.photos = this.Q.E2();
                tL_message.rich_message.documents = this.Q.B2();
                if (k97Var != null && !k97Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = k97Var.f1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                k97 k97Var2 = new k97(this.currentAccount, tL_message, false, false);
                if (k97Var != null && !k97Var.p) {
                    k97Var2.C = k97Var;
                }
                k97Var2.B0 = true;
                k97Var2.W2 = Boolean.TRUE;
                k97Var2.n0(null);
                k97Var2.w1 = true;
                this.P0.r(xg4.t(k97Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                h02 s = this.P0.s(this.z0, true, new gn9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new xn9(svb.b0(ul.M(22.0f), getThemedColor(svb.Di))));
                    kb7 kb7Var3 = this.P0;
                    int M = ul.M(44.0f);
                    kb7Var3.p0 = true;
                    kb7Var3.Y = M;
                }
                sy5 K = sy5.K(this, this.z0);
                boolean D = ijc.D(this.K.i());
                if (this.K.M4()) {
                    K.b(R.drawable.msg_calendar2, fg6.M0(D ? 2131745187 : 2131745532, null), new bu((Object) this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, fg6.M0(2131745259, null), new hn9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, fg6.M0(2131745256, null), new hn9(this, (byte) 6), false);
                }
                K.b0();
                this.P0.q(K);
                this.P0.show();
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                return true;
            }
        }
        return false;
    }

    public final void q0(int i, int i2) {
        op9 op9Var = this.Q;
        op9Var.l4 = op9Var.T2();
        b32 b32Var = new b32(getParentActivity(), this, false, false, true, getResourceProvider());
        b32Var.d3 = new pn9(this, b32Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.x0();
        b32Var.X0(1, true);
        b32Var.a0(i);
        b32Var.v4 = new on9(this, b32Var);
        b32Var.Z0 = new on9(this, b32Var);
        b32Var.Y0 = new qn9(this, b32Var);
        b32Var.v0();
        if (i2 != 0) {
            b32Var.I0(i2);
        }
        b32Var.v(true, false);
        b32Var.show();
    }

    public final boolean s0() {
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.t2()) {
            return false;
        }
        TL_iv.RichMessage l2 = this.N ? null : this.Q.l2();
        if (l2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        ts1 ts1Var = this.K.a0;
        if (l2 != null && !this.N) {
            op9 op9Var = this.Q;
            if (op9Var.n3() && !tq9.d(op9Var.u3, op9Var.v3) && ts1Var != null) {
                SpannableStringBuilder g = tq9.g(this.Q.u3);
                gw1 gw1Var = ts1Var.E3;
                if (ts1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                yx3.m(spannableStringBuilder, ts1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                um[] umVarArr = (um[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), um.class);
                if (umVarArr != null) {
                    for (um umVar : umVarArr) {
                        umVar.applyFontMetrics(ts1Var.F0.getPaint().getFontMetricsInt(), jm.f());
                    }
                }
                t89.c(spannableStringBuilder);
                if (gw1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    yw6.d0(ts1Var.R).U1(gw1Var.a(), gw1Var.N5(gw1Var.F5), charSequenceArr[0], yw6.d0(ts1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ts1Var.setRichDraftPreview(null);
                if (ts1Var.F0.getText() != null) {
                    ts1Var.F0.getText().clear();
                }
                ts1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        yw6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        gw1 gw1Var2 = this.K;
        mediaDataController.U1(a, gw1Var2.N5(gw1Var2.F5), "", null, null, null, null, 0L, false, false, l2);
        TL_iv.RichMessage richMessage = l2;
        if (ts1Var == null) {
            return true;
        }
        ts1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final en9 t0() {
        en9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            en9 en9Var = this.S0;
            return en9Var != null ? en9Var : this.Q.S2();
        }
        this.S0 = focusedEditTextOrNull;
        this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int u0(en9 en9Var) {
        return (en9Var != this.S0 || this.Q.getFocusedEditTextOrNull() == en9Var) ? Math.max(0, en9Var.getSelectionEnd()) : Math.min(this.T0, en9Var.length());
    }

    public final void v0() {
        byte b = 0;
        if (!j0()) {
            if (i0()) {
                xj.I(getParentActivity(), this.K.a(), new sg9((Object) this, (byte) 2), getResourceProvider());
                return;
            } else {
                w0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        op9 op9Var = this.Q;
        Objects.requireNonNull(op9Var);
        r0(getResourceProvider(), parentActivity, new g92(op9Var, b), new hn9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [mn9] */
    public final void w0(final int i, final int i2, final boolean z) {
        ts1 ts1Var;
        e02 e02Var;
        if (j0()) {
            Activity parentActivity = getParentActivity();
            op9 op9Var = this.Q;
            Objects.requireNonNull(op9Var);
            r0(getResourceProvider(), parentActivity, new g92(op9Var, (byte) 0), new hn9(this, (byte) 4));
            return;
        }
        if (this.K == null || !this.Q.n3() || this.Q.p3()) {
            return;
        }
        if (!this.Q.P3()) {
            G0();
            return;
        }
        if (!qh7.s1(this.currentAccount).E4()) {
            ts1 ts1Var2 = this.K.a0;
            if (ts1Var2 != null) {
                this.N = true;
                Runnable runnable = this.L;
                if (runnable != null) {
                    runnable.run();
                }
                ts1Var2.C1(tq9.g(this.Q.u3), z, i, i2);
                finishFragment();
                return;
            }
            return;
        }
        this.N = true;
        final ArrayList c3 = this.Q.c3();
        if (c3.isEmpty()) {
            return;
        }
        final ArrayList E2 = this.Q.E2();
        final ArrayList B2 = this.Q.B2();
        final ArrayList a = sq9.a(this.currentAccount, c3);
        final long a2 = this.K.a();
        gw1 gw1Var = this.K;
        final k97 k97Var = gw1Var.F5;
        final k97 k97Var2 = gw1Var.m4;
        final vv1 vv1Var = gw1Var.D5;
        final long j7 = gw1Var.j7();
        final gca X6 = this.K.X6();
        final k97 k97Var3 = this.r;
        ?? r0 = new Runnable() { // from class: mn9
            @Override // java.lang.Runnable
            public final void run() {
                yn9.this.m0(k97Var3, c3, E2, B2, a, a2, k97Var, k97Var2, vv1Var, z, i, i2, X6, j7);
            }
        };
        Runnable runnable2 = this.L;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (k97Var3 == null && (ts1Var = this.K.a0) != null && (e02Var = ts1Var.O3) != null) {
            e02Var.v(null, z, i, i2, 0L);
        }
        if (i == 0 || k97Var3 != null) {
            r0.run();
            finishFragment();
        } else {
            this.O0 = r0;
            finishFragment();
        }
    }

    public final void x0(boolean z) {
        ArrayList arrayList = this.m0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            un9 un9Var = (un9) obj;
            if (((Integer) un9Var.getTag()).intValue() == 1) {
                un9Var.setEnabled(z);
            }
        }
    }

    public final void y0(boolean z, boolean z2) {
        un9 un9Var = this.r0;
        if (un9Var != null) {
            un9Var.setEnabled(z);
        }
        un9 un9Var2 = this.s0;
        if (un9Var2 != null) {
            un9Var2.setEnabled(z2);
        }
        un9 un9Var3 = this.t0;
        if (un9Var3 != null) {
            un9Var3.setEnabled(z);
        }
        un9 un9Var4 = this.u0;
        if (un9Var4 != null) {
            un9Var4.setEnabled(z);
        }
    }

    public final void z0(boolean z, boolean z2) {
        if (this.K0 == z && z2) {
            return;
        }
        this.K0 = z;
        float f = z ? 1.15f : 1.0f;
        g99 g99Var = this.x0;
        if (z2) {
            g99Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(n63.h).start();
        } else {
            g99Var.animate().cancel();
            this.x0.setScaleX(f);
            this.x0.setScaleY(f);
        }
        qwb.s(this.x0, z ? svb.q7 : svb.G6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        d99 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.b0 > 34) {
                    animatedDrawable.J(0, false, false);
                }
                animatedDrawable.L(33);
            } else {
                animatedDrawable.L(0);
            }
            animatedDrawable.start();
        }
    }

    public yn9(String str) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new hn9(this, (byte) 0);
        this.f = str;
    }

    public yn9(TL_iv.RichMessage richMessage) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new hn9(this, (byte) 0);
        this.b = richMessage;
    }
}
