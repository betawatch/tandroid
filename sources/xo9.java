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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xo9 extends e implements uv7 {
    public sa9 A0;
    public g16 B0;
    public ll3 C0;
    public rse D0;
    public t54 E0;
    public boolean F0;
    public boolean G0;
    public RectF H;
    public int H0;
    public boolean I;
    public int I0;
    public final int[] J;
    public int J0;
    public int[] K;
    public boolean K0;
    public int[] L;
    public ko9 L0;
    public float M;
    public int M0;
    public yv1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public lo9 R0;
    public ro9 S;
    public vc7 S0;
    public mq9 T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public do9 V0;
    public FrameLayout W;
    public int W0;
    public ImageView X;
    public int X0;
    public LinearLayout Y;
    public int Y0;
    public ImageView Z;
    public boolean Z0;
    public final Editable a;
    public ImageView a0;
    public int a1;
    public final ylc b;
    public FrameLayout b0;
    public int b1;
    public int c;
    public FrameLayout c0;
    public int c1;
    public int d;
    public FrameLayout d0;
    public boolean d1;
    public boolean e;
    public LinearLayout e0;
    public final String f;
    public m02 f0;
    public ImageView g0;
    public CharSequence h;
    public od4 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public oje l0;
    public LinearLayout m0;
    public CharSequence n;
    public so9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public xa7 r;
    public LinearLayout r0;
    public tb2 s;
    public LinearLayout s0;
    public to9 t0;
    public to9 u0;
    public to9 v0;
    public rs1 w;
    public to9 w0;
    public final Rect x;
    public to9 x0;
    public in0 y;
    public to9 y0;
    public FrameLayout z0;

    public xo9(ylc ylcVar) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new go9(this, (byte) 0);
        this.b = ylcVar;
    }

    public static String l0(int i) {
        if (i == 1) {
            return ki6.M0(2131754849, null);
        }
        if (i == 2) {
            return ki6.M0(2131754855, null);
        }
        if (i == 4) {
            return ki6.M0(2131754850, null);
        }
        if (i == 7) {
            return ki6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return ki6.M0(2131754864, null);
    }

    public static String n0(int i) {
        if (i == 1) {
            return ki6.M0(2131753626, null);
        }
        if (i == 2) {
            return ki6.M0(2131748729, null);
        }
        if (i == 16) {
            return ki6.M0(2131743338, null);
        }
        if (i == 8) {
            return ki6.M0(2131743886, null);
        }
        if (i == 256) {
            return ki6.M0(2131744715, null);
        }
        if (i == 4) {
            return ki6.M0(2131747984, null);
        }
        if (i == 65536) {
            return ki6.M0(2131748945, null);
        }
        if (i == 16384) {
            return ki6.M0(2131743874, null);
        }
        if (i == 32768) {
            return ki6.M0(2131743776, null);
        }
        return null;
    }

    public static void z0(wie wieVar, Context context, Runnable runnable, Runnable runnable2) {
        dz0 h = g59.h(1, wieVar, context, false);
        LinearLayout j = g59.j(context, 1);
        h.Q = j;
        ImageView l = rh4.l(context, R.drawable.large_article);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int M = nm.M(80.0f);
        int i = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        l.setBackground(I);
        cke.j(l, I, M2, null, wieVar);
        j.addView(l, nqh.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131753994, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        int i2 = aje.A6;
        cke.X(textView, i2, wieVar);
        TextView l2 = g59.l(j, textView, nqh.t(-1, -2, 49, 25, 16, 25, 0), context);
        l2.setText(nm.X2(ki6.M0(2131753995, null)));
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        cke.X(l2, i2, wieVar);
        j.addView(l2, nqh.t(-1, -2, 49, 25, 11, 25, 0));
        v61 h2 = emb.h(24, wieVar, context, true);
        h2.setText(ki6.M0(2131753996, null));
        j.addView(h2, nqh.t(-1, 48, 49, 14, 31, 14, 0));
        v61 h3 = emb.h(24, wieVar, context, false);
        h3.setText(ki6.M0(2131753997, null));
        j.addView(h3, nqh.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        h2.setOnClickListener(new ho9(h, runnable2, (byte) 0));
        h3.setOnClickListener(new ho9(h, runnable, (byte) 1));
    }

    public final boolean A0() {
        Runnable runnable;
        if (this.N == null || this.r != null || !this.T.v2()) {
            return false;
        }
        ylc n2 = this.Q ? null : this.T.n2();
        if (n2 == null && (runnable = this.P) != null) {
            runnable.run();
        }
        rs1 rs1Var = this.N.e0;
        if (n2 != null && !this.Q) {
            mq9 mq9Var = this.T;
            if (mq9Var.p3() && !sr9.d(mq9Var.w3, mq9Var.x3) && rs1Var != null) {
                SpannableStringBuilder g = sr9.g(this.T.w3);
                yv1 yv1Var = rs1Var.H3;
                if (rs1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                nz3.m(spannableStringBuilder, rs1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class);
                if (nnVarArr != null) {
                    for (nn nnVar : nnVarArr) {
                        nnVar.applyFontMetrics(rs1Var.I0.getPaint().getFontMetricsInt(), cn.f());
                    }
                }
                fa9.c(spannableStringBuilder);
                if (yv1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    sy6.e0(rs1Var.U).W1(yv1Var.a(), yv1Var.U5(yv1Var.K5), charSequenceArr[0], sy6.e0(rs1Var.U).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                rs1Var.setRichDraftPreview(null);
                if (rs1Var.I0.getText() != null) {
                    rs1Var.I0.getText().clear();
                }
                rs1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        sy6 mediaDataController = getMediaDataController();
        long a = this.N.a();
        yv1 yv1Var2 = this.N;
        mediaDataController.W1(a, yv1Var2.U5(yv1Var2.K5), "", null, null, null, null, 0L, false, false, n2);
        ylc ylcVar = n2;
        if (rs1Var == null) {
            return true;
        }
        rs1Var.setRichDraftPreview(ylcVar);
        return true;
    }

    public final do9 B0() {
        do9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            do9 do9Var = this.V0;
            return do9Var != null ? do9Var : this.T.U2();
        }
        this.V0 = focusedEditTextOrNull;
        this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int C0(do9 do9Var) {
        return (do9Var != this.V0 || this.T.getFocusedEditTextOrNull() == do9Var) ? Math.max(0, do9Var.getSelectionEnd()) : Math.min(this.W0, do9Var.length());
    }

    public final void D0() {
        byte b = 0;
        if (!r0()) {
            if (q0()) {
                qk.I(getParentActivity(), this.N.a(), new p77((Object) this, (byte) 18), getResourceProvider());
                return;
            } else {
                E0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        mq9 mq9Var = this.T;
        Objects.requireNonNull(mq9Var);
        z0(getResourceProvider(), parentActivity, new b92(mq9Var, b), new go9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [lo9] */
    public final void E0(final int i, final int i2, final boolean z) {
        rs1 rs1Var;
        yz1 yz1Var;
        if (r0()) {
            Activity parentActivity = getParentActivity();
            mq9 mq9Var = this.T;
            Objects.requireNonNull(mq9Var);
            z0(getResourceProvider(), parentActivity, new b92(mq9Var, (byte) 0), new go9(this, (byte) 4));
            return;
        }
        if (this.N == null || !this.T.p3() || this.T.r3()) {
            return;
        }
        if (!this.T.R3()) {
            O0();
            return;
        }
        if (!gj7.w1(this.currentAccount).K4()) {
            rs1 rs1Var2 = this.N.e0;
            if (rs1Var2 != null) {
                this.Q = true;
                Runnable runnable = this.O;
                if (runnable != null) {
                    runnable.run();
                }
                rs1Var2.J1(sr9.g(this.T.w3), z, i, i2);
                finishFragment();
                return;
            }
            return;
        }
        this.Q = true;
        final ArrayList e3 = this.T.e3();
        if (e3.isEmpty()) {
            return;
        }
        final ArrayList G2 = this.T.G2();
        final ArrayList D2 = this.T.D2();
        final ArrayList a = rr9.a(this.currentAccount, e3);
        final long a2 = this.N.a();
        yv1 yv1Var = this.N;
        final xa7 xa7Var = yv1Var.K5;
        final xa7 xa7Var2 = yv1Var.q4;
        final pv1 pv1Var = yv1Var.I5;
        final long t7 = yv1Var.t7();
        final fda h7 = this.N.h7();
        final xa7 xa7Var3 = this.r;
        ?? r0 = new Runnable() { // from class: lo9
            @Override // java.lang.Runnable
            public final void run() {
                xo9.this.u0(xa7Var3, e3, G2, D2, a, a2, xa7Var, xa7Var2, pv1Var, z, i, i2, h7, t7);
            }
        };
        Runnable runnable2 = this.O;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (xa7Var3 == null && (rs1Var = this.N.e0) != null && (yz1Var = rs1Var.R3) != null) {
            yz1Var.o(null, z, i, i2, 0L);
        }
        if (i == 0 || xa7Var3 != null) {
            r0.run();
            finishFragment();
        } else {
            this.R0 = r0;
            finishFragment();
        }
    }

    public final void F0(boolean z) {
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            to9 to9Var = (to9) obj;
            if (((Integer) to9Var.getTag()).intValue() == 1) {
                to9Var.setEnabled(z);
            }
        }
    }

    public final void G0(boolean z, boolean z2) {
        to9 to9Var = this.u0;
        if (to9Var != null) {
            to9Var.setEnabled(z);
        }
        to9 to9Var2 = this.v0;
        if (to9Var2 != null) {
            to9Var2.setEnabled(z2);
        }
        to9 to9Var3 = this.w0;
        if (to9Var3 != null) {
            to9Var3.setEnabled(z);
        }
        to9 to9Var4 = this.x0;
        if (to9Var4 != null) {
            to9Var4.setEnabled(z);
        }
    }

    public final void H0(boolean z, boolean z2) {
        if (this.N0 == z && z2) {
            return;
        }
        this.N0 = z;
        float f = z ? 1.15f : 1.0f;
        sa9 sa9Var = this.A0;
        if (z2) {
            sa9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(h63.h).start();
        } else {
            sa9Var.animate().cancel();
            this.A0.setScaleX(f);
            this.A0.setScaleY(f);
        }
        cke.s(this.A0, z ? aje.k7 : aje.A6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        pa9 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.e0 > 34) {
                    animatedDrawable.J(0, false, false);
                }
                animatedDrawable.L(33);
            } else {
                animatedDrawable.L(0);
            }
            animatedDrawable.start();
        }
    }

    public final void I0() {
        this.s.getLocationInWindow(this.J);
        if (this.H == null) {
            this.H = new RectF();
        }
        RectF rectF = new RectF(this.y.getBounds());
        this.H = rectF;
        rectF.offset(r1[0], r1[1]);
        int[] iArr = this.K;
        if (iArr == null) {
            iArr = new int[2];
            this.K = iArr;
        }
        this.w.getLocationInWindow(iArr);
        int[] iArr2 = this.L;
        if (iArr2 == null) {
            iArr2 = new int[2];
            this.L = iArr2;
        }
        iArr2[0] = this.T.getPaddingLeft();
        this.L[1] = this.T.getPaddingTop();
        this.L[0] = (int) (r0[0] - (this.w.I0.getX() - nm.M(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        nm0 V2;
        int i;
        int size;
        int i2;
        che textSelectionHelper = this.T.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            V2 = this.T.V2();
        } else {
            int i3 = textSelectionHelper.p0;
            V2 = i3 == textSelectionHelper.s0 ? this.T.J4(i3) : null;
        }
        if (this.T.W2() == null) {
            if (V2 != null) {
                if (!V2.a() && !V2.b() && !V2.c()) {
                    TL_iv.PageBlock pageBlock = V2.b;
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
                            ArrayList arrayList = this.j0;
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                to9 to9Var = (to9) obj;
                                int intValue = ((Integer) to9Var.getTag()).intValue();
                                to9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    to9Var.setEnabled(true);
                                    if (V2 == null) {
                                        to9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = V2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            to9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            to9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            to9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            to9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            to9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            to9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            to9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            to9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            to9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            to9Var.e(R.drawable.iv_footer);
                                        } else {
                                            to9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (V2.a()) {
                                            to9Var.e(R.drawable.iv_todo);
                                        } else if (V2.c()) {
                                            to9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            to9Var.a();
                                        }
                                    } else if (i == 8) {
                                        to9Var.e(R.drawable.iv_details);
                                    } else {
                                        to9Var.a();
                                    }
                                } else {
                                    to9Var.setEnabled(i != 4);
                                    to9Var.a();
                                }
                            }
                        }
                    }
                }
                i = 2;
                ArrayList arrayList2 = this.j0;
                size = arrayList2.size();
                i2 = 0;
                while (i2 < size) {
                }
            }
            i = 0;
            ArrayList arrayList22 = this.j0;
            size = arrayList22.size();
            i2 = 0;
            while (i2 < size) {
            }
        }
        i = 4;
        ArrayList arrayList222 = this.j0;
        size = arrayList222.size();
        i2 = 0;
        while (i2 < size) {
        }
    }

    public final void K0(int i, boolean z) {
        if (this.O0 == i) {
            return;
        }
        this.O0 = i;
        LinearLayout linearLayout = this.e0;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = this.e0.animate().alpha(this.O0 == 0 ? 1.0f : 0.0f).scaleX(this.O0 == 0 ? 1.0f : 0.8f).scaleY(this.O0 == 0 ? 1.0f : 0.8f).translationY(this.O0 == 0 ? 0.0f : nm.M(30.0f)).setDuration(420L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).withEndAction(new go9(this, (byte) 1)).start();
            this.l0.setVisibility(0);
            this.l0.animate().alpha(this.O0 == 1 ? 1.0f : 0.0f).scaleX(this.O0 == 1 ? 1.0f : 0.8f).scaleY(this.O0 == 1 ? 1.0f : 0.8f).translationY(this.O0 == 1 ? 0.0f : nm.M(30.0f)).setDuration(420L).setInterpolator(h63Var).withEndAction(new go9(this, (byte) 2)).start();
            this.z0.setVisibility(0);
            this.z0.animate().alpha(this.O0 == 2 ? 1.0f : 0.0f).scaleX(this.O0 == 2 ? 1.0f : 0.8f).scaleY(this.O0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(h63Var).withEndAction(new go9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.e0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.e0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.e0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.e0.setTranslationY(i == 0 ? 0.0f : nm.M(30.0f));
        this.l0.setVisibility(i == 1 ? 0 : 8);
        this.l0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.l0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.l0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.l0.setTranslationY(i == 1 ? 0.0f : nm.M(30.0f));
        this.z0.setVisibility(i != 2 ? 8 : 0);
        this.z0.setAlpha(i == 2 ? 1.0f : 0.0f);
        this.z0.setScaleX(i == 2 ? 1.0f : 0.8f);
        this.z0.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public final void L0() {
        boolean z;
        boolean z2;
        int max;
        int max2;
        che textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        to9 to9Var = this.y0;
        boolean z3 = false;
        if (to9Var != null) {
            mq9 mq9Var = this.T;
            int[] M4 = mq9Var.M4();
            to9Var.setSelected(M4 != null && mq9Var.M3(M4[0], M4[1]));
        }
        boolean Q3 = this.T.Q3();
        mq9 mq9Var2 = this.T;
        if (Q3) {
            che textSelectionHelper2 = mq9Var2.getTextSelectionHelper();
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
                to9 to9Var2 = (to9) obj;
                to9Var2.setSelected(this.T.P3(((Integer) to9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            do9 Z4 = z4 ? this.T.Z4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = Z4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), Z4.length()));
            to9 to9Var3 = this.u0;
            if (to9Var3 != null) {
                to9Var3.setSelected(Z4 != null && max3 < max4 && ju9.h(Z4.getText(), max3, max4));
            }
            to9 to9Var4 = this.w0;
            if (to9Var4 != null) {
                if (Z4 != null && max3 < max4 && ju9.g(Z4.getText(), max3, max4)) {
                    z3 = true;
                }
                to9Var4.setSelected(z3);
            }
            F0(true);
            G0(z4, this.T.p2());
            return;
        }
        if (mq9Var2.B3()) {
            che textSelectionHelper3 = this.T.getTextSelectionHelper();
            do9 x2 = this.T.x2(textSelectionHelper3.p0);
            int i7 = textSelectionHelper3.r0;
            int i8 = textSelectionHelper3.u0;
            if (x2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i7, i8), x2.length()));
                max2 = Math.max(0, Math.min(Math.max(i7, i8), x2.length()));
            }
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                to9 to9Var5 = (to9) obj2;
                to9Var5.setSelected((x2 == null || max >= max2 || (x2.c(max, max2) & ((Integer) to9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            to9 to9Var6 = this.u0;
            if (to9Var6 != null) {
                to9Var6.setSelected(x2 != null && max < max2 && ju9.h(x2.getText(), max, max2));
            }
            to9 to9Var7 = this.w0;
            if (to9Var7 != null) {
                if (x2 != null && max < max2 && ju9.g(x2.getText(), max, max2)) {
                    z3 = true;
                }
                to9Var7.setSelected(z3);
            }
            F0(true);
            G0(true, this.T.p2());
            return;
        }
        int i10 = textSelectionHelper.p0;
        int i11 = textSelectionHelper.s0;
        int i12 = textSelectionHelper.r0;
        int i13 = textSelectionHelper.u0;
        boolean z5 = i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.T.A4.size();
        int size3 = arrayList.size();
        int i14 = 0;
        while (i14 < size3) {
            int i15 = i14 + 1;
            to9 to9Var8 = (to9) arrayList.get(i14);
            to9Var8.setSelected(z5 && this.T.O3(((Integer) to9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        F0(!this.T.N3());
        to9 to9Var9 = this.u0;
        if (to9Var9 != null) {
            if (z5) {
                Editable S4 = this.T.S4(i10, i12, i11, i13);
                if (S4 == null ? false : ju9.h(S4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    to9Var9.setSelected(z2);
                }
            }
            z2 = false;
            to9Var9.setSelected(z2);
        }
        to9 to9Var10 = this.w0;
        if (to9Var10 != null) {
            if (z5) {
                Editable S42 = this.T.S4(i10, i12, i11, i13);
                if (S42 == null ? false : ju9.g(S42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    to9Var10.setSelected(z);
                }
            }
            z = false;
            to9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        G0(z3, this.T.p2());
    }

    public final void M0() {
        boolean v2 = this.T.v2();
        bp9 bp9Var = this.T.U3;
        boolean z = (bp9Var == null || bp9Var.c.isEmpty()) ? false : true;
        ImageView imageView = this.Z;
        if (imageView != null) {
            imageView.setEnabled(v2);
            this.Z.setAlpha(v2 ? 1.0f : 0.35f);
        }
        ImageView imageView2 = this.a0;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
            this.a0.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void N0() {
        int i = 0;
        boolean z = (gj7.w1(this.currentAccount).K4() || b6f.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((to9) obj).setPremiumLocked(z);
        }
    }

    public final void O0() {
        if (this.C0 == null) {
            return;
        }
        boolean R3 = this.T.R3();
        this.C0.setEnabled(R3);
        vs8.t(this.C0.animate(), R3 ? 1.0f : 0.5f, 150L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.S = new ro9(this, context);
        byte b2 = 1;
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = gj7.f1().getInt("kbd_height", nm.M(200.0f));
        this.J0 = gj7.f1().getInt("kbd_height_land3", nm.M(200.0f));
        ko9 ko9Var = new ko9();
        this.L0 = ko9Var;
        this.S.r.add(ko9Var);
        mq9 mq9Var = new mq9(context, this.currentAccount, getResourceProvider(), new q19(this, (byte) 7));
        this.T = mq9Var;
        mq9Var.setFileRefParentObject(this.r);
        this.S.addView(this.T, nqh.e(-1, -1, yv7.D1));
        this.S.addView(this.T.getOverlayView(), nqh.c(-1.0f, -1));
        ylc ylcVar = this.b;
        if (ylcVar != null) {
            mq9 mq9Var2 = this.T;
            ArrayList arrayList2 = mq9Var2.w3;
            mq9Var2.v3 = ylcVar;
            mq9.b3(arrayList2, ylcVar.blocks, mq9Var2.x3);
            mq9Var2.b4();
            for (int i = 0; i < arrayList2.size(); i++) {
                mq9Var2.F4((nm0) arrayList2.get(i));
            }
            mq9Var2.j3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                mq9 mq9Var3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = mq9Var3.x3;
                ArrayList arrayList3 = mq9Var3.w3;
                if (!TextUtils.isEmpty(charSequence)) {
                    mq9.b3(arrayList3, sr9.b(charSequence), hashMap);
                }
                arrayList3.addAll(mq9Var3.G4(tq9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    mq9.b3(arrayList3, sr9.b(charSequence2), hashMap);
                }
                mq9Var3.b4();
                mq9Var3.j3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        bp9 bp9Var = this.T.U3;
        if (bp9Var != null) {
            bp9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = aje.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), aje.q1(0.0f, getThemedColor(i2))}));
        this.S.addView(this.U, nqh.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{aje.q1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.S.addView(this.V, nqh.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, nqh.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = aje.c6;
        imageView3.setBackground(new wo9(aje.X(themedColor, aje.s(themedColor2, getThemedColor(i3)), nm.M(22.0f), nm.M(22.0f))));
        ImageView imageView4 = this.X;
        int i4 = aje.A6;
        wie resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView4, i4, resourceProvider, mode);
        cxh.a(this.X);
        this.X.setContentDescription(ki6.M0(2131754874, null));
        this.X.setOnClickListener(new fo9(this, (byte) 2));
        this.W.addView(this.X, nqh.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i2))));
        this.W.addView(this.Y, nqh.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.Z.setScaleType(scaleType);
        cke.R(this.Z, aje.d0(getThemedColor(i3), 1, -1), null, cke.M(i3), getResourceProvider());
        cke.s(this.Z, i4, getResourceProvider(), mode);
        cxh.a(this.Z);
        this.Z.setContentDescription(ki6.M0(2131743336, null));
        this.Z.setOnClickListener(new fo9(this, (byte) 3));
        this.Y.addView(this.Z, nqh.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.a0.setScaleType(scaleType);
        cke.R(this.a0, aje.d0(getThemedColor(i3), 1, -1), null, cke.M(i3), getResourceProvider());
        cke.s(this.a0, i4, getResourceProvider(), mode);
        cxh.a(this.a0);
        this.a0.setContentDescription(ki6.M0(2131745906, null));
        this.a0.setOnClickListener(new fo9(this, (byte) 4));
        this.Y.addView(this.a0, nqh.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, nqh.e(-1, yv7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, nqh.e(-1, yv7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.d0.addView(this.e0, nqh.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new qd(context));
        this.g0.setScaleType(scaleType);
        cke.s(this.g0, i4, getResourceProvider(), mode);
        this.g0.setBackground(new wo9(aje.X(getThemedColor(i2), aje.s(getThemedColor(i2), getThemedColor(i3)), nm.M(22.0f), nm.M(22.0f))));
        this.e0.addView(this.g0, nqh.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        cxh.a(this.g0);
        this.g0.setContentDescription(ki6.M0(2131755003, null));
        this.g0.setOnClickListener(new fo9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, nqh.e(-2, 44, 81));
        od4 od4Var = new od4(context, (byte) 1);
        this.h0 = od4Var;
        od4Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new hk((byte) 12));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, nqh.c(-1.0f, -1));
        m02 m02Var = new m02(context, 24);
        this.f0 = m02Var;
        m02Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        cke.s(this.f0, i4, getResourceProvider(), mode);
        cke.R(this.f0, aje.X(getThemedColor(i2), getThemedColor(i3), nm.M(20.0f), nm.M(20.0f)), cke.M(i2), cke.M(i3), getResourceProvider());
        this.f0.j(k02.e, false);
        this.i0.addView(this.f0, nqh.r(38, 38, 16));
        cxh.a(this.f0);
        this.f0.setContentDescription(ki6.M0(2131754880, null));
        this.f0.setOnClickListener(new fo9(this, (byte) 6));
        h0(R.drawable.iv_text, 1, false).setOnClickListener(new zx8(this, context, (byte) 8));
        h0(R.drawable.iv_lists, 2, true).setOnClickListener(new fo9(this, (byte) 7));
        h0(R.drawable.iv_table, 4, true).setOnClickListener(new fo9(this, (byte) 8));
        h0(R.drawable.iv_math, 7, true).setOnClickListener(new fo9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.k0.setScaleType(scaleType);
        cke.s(this.k0, i4, getResourceProvider(), mode);
        cke.R(this.k0, aje.X(getThemedColor(i2), getThemedColor(i3), nm.M(20.0f), nm.M(20.0f)), cke.M(i2), cke.M(i3), getResourceProvider());
        this.i0.addView(this.k0, nqh.t(38, 38, 16, 2, 0, 0, 0));
        cxh.a(this.k0);
        this.k0.setContentDescription(ki6.M0(2131754917, null));
        this.k0.setOnClickListener(new fo9(this, (byte) 11));
        this.e0.addView(frameLayout5, nqh.l(1.0f, 0, 44));
        oje ojeVar = new oje((byte) 14, context, this);
        this.l0 = ojeVar;
        ojeVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.c0.addView(this.l0, nqh.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.c0.addView(this.z0, nqh.e(80, 60, 81));
        sa9 sa9Var = new sa9(context);
        this.A0 = sa9Var;
        sa9Var.f(R.raw.group_pip_delete_icon, nm.M(16.0f), nm.M(16.0f), null);
        pa9 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        cke.s(this.A0, i4, getResourceProvider(), mode);
        this.A0.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i2))));
        this.z0.addView(this.A0, nqh.e(-1, -1, yv7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(frameLayout8, nqh.c(44.0f, -2));
        so9 so9Var = new so9(this, context);
        this.n0 = so9Var;
        so9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        byte b3 = 13;
        this.n0.setOutlineProvider(new hk(b3));
        frameLayout8.addView(this.n0, nqh.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.n0.addView(this.m0, new FrameLayout.LayoutParams(-2, -1));
        i0(context, R.drawable.formatting_bold, 1, false);
        i0(context, R.drawable.formatting_italic, 2, false);
        i0(context, R.drawable.formatting_underline, 16, false);
        i0(context, R.drawable.formatting_strikethrough, 8, false);
        i0(context, R.drawable.formatting_spoiler, 256, false);
        i0(context, R.drawable.iv_code, 4, false);
        i0(context, R.drawable.formatting_marked, 65536, true);
        i0(context, R.drawable.iv_sub, TLObject.FLAG_14, true);
        i0(context, R.drawable.iv_super, 32768, true);
        to9 to9Var = new to9(R.drawable.iv_quote, getResourceProvider(), context);
        this.y0 = to9Var;
        to9Var.setContentDescription(ki6.M0(2131746004, null));
        this.y0.setOnClickListener(new fo9(this, (byte) 12));
        LinearLayout linearLayout5 = this.m0;
        linearLayout5.addView(this.y0, nqh.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        to9 to9Var2 = new to9(R.drawable.iv_button, getResourceProvider(), context);
        this.v0 = to9Var2;
        to9Var2.setContentDescription(ki6.M0(2131745572, null));
        this.v0.setOnClickListener(new fo9(this, b3));
        LinearLayout linearLayout6 = this.m0;
        linearLayout6.addView(this.v0, nqh.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.r0.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.r0, nqh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        to9 to9Var3 = new to9(R.drawable.media_link_24, getResourceProvider(), context);
        this.u0 = to9Var3;
        to9Var3.setContentDescription(ki6.M0(2131751667, null));
        this.u0.setOnClickListener(new fo9(this, (byte) 14));
        this.r0.addView(this.u0, nqh.r(38, 38, 16));
        to9 to9Var4 = new to9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.w0 = to9Var4;
        to9Var4.setContentDescription(ki6.M0(2131754857, null));
        this.w0.setOnClickListener(new fo9(this, (byte) 15));
        this.r0.addView(this.w0, nqh.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.s0.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.s0, nqh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        to9 to9Var5 = new to9(R.drawable.iv_math, getResourceProvider(), context);
        this.x0 = to9Var5;
        to9Var5.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(ki6.M0(2131754859, null));
        this.x0.setOnClickListener(new fo9(this, (byte) 16));
        this.s0.addView(this.x0, nqh.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.q0.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.q0, 0, nqh.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        to9 to9Var6 = new to9(0, getResourceProvider(), context);
        this.t0 = to9Var6;
        to9Var6.setImageDrawable(new qd(context));
        this.t0.setContentDescription(ki6.M0(2131755003, null));
        this.t0.setOnClickListener(new fo9(this, b));
        this.q0.addView(this.t0, nqh.r(38, 38, 16));
        ll3 ll3Var = new ll3(this, context, this.r != null ? R.drawable.input_done : q0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.C0 = ll3Var;
        ll3Var.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(aje.Je))));
        cxh.a(this.C0);
        this.e0.addView(this.C0, nqh.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(ki6.M0(2131745196, null));
        this.C0.setOnClickListener(new fo9(this, b2));
        this.C0.setOnLongClickListener(new ku(this, (byte) 14));
        ll3 ll3Var2 = this.C0;
        if (ll3Var2 != null) {
            ll3Var2.setLocked(r0());
        }
        this.S.setPadding(0, nm.m, 0, 0);
        m0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new d92(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.H2();
            this.e = false;
        }
        ro9 ro9Var = this.S;
        this.fragmentView = ro9Var;
        return ro9Var;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.o5) {
            ll3 ll3Var = this.C0;
            if (ll3Var != null) {
                ll3Var.setLocked(r0());
            }
            N0();
        }
    }

    public final to9 h0(int i, int i2, boolean z) {
        to9 to9Var = new to9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            to9Var.d();
            this.R.add(to9Var);
        }
        to9Var.setTag(Integer.valueOf(i2));
        to9Var.setContentDescription(l0(i2));
        this.j0.add(to9Var);
        LinearLayout linearLayout = this.i0;
        linearLayout.addView(to9Var, nqh.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return to9Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(Context context, int i, int i2, boolean z) {
        to9 to9Var = new to9(i, getResourceProvider(), context);
        if (z) {
            to9Var.d();
            this.R.add(to9Var);
        }
        to9Var.setTag(Integer.valueOf(i2));
        to9Var.setContentDescription(n0(i2));
        to9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(to9Var);
        LinearLayout linearLayout = this.m0;
        linearLayout.addView(to9Var, nqh.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        mq9 mq9Var = this.T;
        if (mq9Var == null || !mq9Var.y3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0(boolean z) {
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U0, z ? 1.0f : 0.0f);
        this.T0 = ofFloat;
        ofFloat.addUpdateListener(new io9(this, (byte) 1));
        this.T0.setInterpolator(h63.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    public final void k0() {
        FrameLayout.LayoutParams layoutParams;
        t54 t54Var = this.E0;
        if (t54Var == null || (layoutParams = (FrameLayout.LayoutParams) t54Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.S == null ? o0() : Math.max(o0(), ((r2.getMeasuredHeight() - this.S.getPaddingTop()) - nm.M(240.0f)) - this.X0)) - r1) * this.U0) + o0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.E0.setLayoutParams(layoutParams);
        }
    }

    public final void m0() {
        FrameLayout.LayoutParams layoutParams;
        t54 t54Var = this.E0;
        if (t54Var != null && (layoutParams = (FrameLayout.LayoutParams) t54Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        k0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, nm.M(60.0f), 0, nm.M(110.0f) + max);
        mq9 mq9Var = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        mq9Var.Z3 = i3;
        mq9Var.a4 = i4;
        mq9Var.b4 = i5;
        this.c0.setTranslationY(-max);
        this.V.setTranslationY(r0 + this.X0);
    }

    public final int o0() {
        Point point = nm.q;
        int i = point.x > point.y ? this.J0 : this.I0;
        return i <= 0 ? nm.M(200.0f) : i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                mq9 mq9Var = this.T;
                Uri data = intent.getData();
                if (data == null) {
                    mq9Var.getClass();
                    return;
                } else {
                    if (mq9Var.getContext() != null) {
                        Utilities.e.b(new e89(mq9Var, data, (byte) 26));
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                this.T.i2(intent.getData());
                return;
            }
        }
        super.onActivityResultFragment(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.G0;
        if (z2) {
            if (z2) {
                this.G0 = false;
                t54 t54Var = this.E0;
                if (t54Var != null) {
                    t54Var.r(false);
                    this.E0.y();
                }
                j0(false);
                return false;
            }
        } else {
            if (this.F0) {
                p0(true);
                return false;
            }
            if (!this.T.K2()) {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!z && !this.Z0) {
            A0();
            this.Z0 = true;
        }
        if (nm.S1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        tb2 tb2Var = this.s;
        this.y = tb2Var.r;
        byte b = 0;
        tb2Var.e = false;
        tb2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.s2.setVisibility(4);
        I0();
        float f = z ? 0.0f : 1.0f;
        this.M = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.I = true;
        this.S.invalidate();
        ofFloat.addUpdateListener(new io9(this, b));
        ofFloat.addListener(new e98((Object) this, (Object) runnable, (byte) 12));
        FrameLayout frameLayout = this.W;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.W;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -nm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property2, nm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<mq9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.W;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -nm.M(16.0f)), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property4, nm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<mq9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(h63.h);
        this.S.post(new lu(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.o5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ko9 ko9Var;
        yv7.f(this.currentAccount).n(this, yv7.o5);
        if (!this.Z0) {
            A0();
            this.Z0 = true;
        }
        lo9 lo9Var = this.R0;
        if (lo9Var != null) {
            this.R0 = null;
            nm.h3(lo9Var);
        }
        vc7 vc7Var = this.S0;
        if (vc7Var != null) {
            vc7Var.g();
            this.S0 = null;
        }
        mq9 mq9Var = this.T;
        if (mq9Var != null) {
            mq9Var.L2();
        }
        rse rseVar = this.D0;
        if (rseVar != null) {
            rseVar.b();
        }
        super.onFragmentDestroy();
        t54 t54Var = this.E0;
        if (t54Var != null) {
            t54Var.z();
        }
        ro9 ro9Var = this.S;
        if (ro9Var == null || (ko9Var = this.L0) == null) {
            return;
        }
        ro9Var.r.remove(ko9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = nm.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final g0g onInsetsInternal(View view, g0g g0gVar) {
        g16 g16Var;
        dx5 f = g0gVar.a.f(3);
        int i = g0gVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z = this.K0;
        boolean z2 = i2 > nm.M(20.0f);
        this.K0 = z2;
        if (z2 && i2 > nm.M(50.0f) && !nm.E && !nm.S1()) {
            Point point = nm.q;
            if (point.x > point.y) {
                this.J0 = i2;
                gj7.f1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                gj7.f1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z && this.F0 && !this.G0) {
            p0(false);
        }
        if (!this.K0 && z && (g16Var = this.B0) != null) {
            g16Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return g0g.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = aje.X5;
            int themedColor = getThemedColor(i);
            int i2 = aje.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = aje.Je;
            int themedColor3 = getThemedColor(i3);
            if (this.d1 && themedColor == this.a1 && themedColor2 == this.b1 && themedColor3 == this.c1) {
                return;
            }
            this.d1 = true;
            this.a1 = themedColor;
            this.b1 = themedColor2;
            this.c1 = themedColor3;
            View view = this.U;
            if (view != null) {
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), aje.q1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.V;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.X;
            if (imageView != null) {
                imageView.setBackground(new wo9(aje.X(getThemedColor(i), aje.s(getThemedColor(i), getThemedColor(i2)), nm.M(22.0f), nm.M(22.0f))));
            }
            LinearLayout linearLayout = this.Y;
            if (linearLayout != null) {
                linearLayout.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.g0;
            if (imageView2 != null) {
                imageView2.setBackground(new wo9(aje.X(getThemedColor(i), aje.s(getThemedColor(i), getThemedColor(i2)), nm.M(22.0f), nm.M(22.0f))));
            }
            sa9 sa9Var = this.A0;
            if (sa9Var != null) {
                sa9Var.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.r0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.s0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.q0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i))));
            }
            ll3 ll3Var = this.C0;
            if (ll3Var != null) {
                ll3Var.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        mq9 mq9Var;
        int i;
        mq9 mq9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (mq9Var2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (mq9Var2.d2(i, i2)) {
                return;
            }
            mq9Var2.post(new lp9(mq9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (mq9Var = this.T) == null || mq9Var.f3()) {
            return;
        }
        mq9Var.post(new b92(mq9Var, (byte) 5));
    }

    public final void p0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            t54 t54Var = this.E0;
            if (t54Var != null) {
                t54Var.r(false);
                this.E0.y();
            }
        }
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        this.U0 = 0.0f;
        this.V0 = null;
        t54 t54Var2 = this.E0;
        if (t54Var2 != null) {
            t54Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            m0();
        }
        m02 m02Var = this.f0;
        if (m02Var != null) {
            m02Var.j(k02.e, z);
        }
    }

    public final boolean q0() {
        yv1 yv1Var;
        return this.r == null && (yv1Var = this.N) != null && yv1Var.f8();
    }

    public final boolean r0() {
        if (gj7.w1(this.currentAccount).K4() || b6f.h(this.currentAccount).p()) {
            return false;
        }
        mq9 mq9Var = this.T;
        return sr9.d(mq9Var.w3, mq9Var.x3);
    }

    public final void s0(Context context, View view) {
        g16 g16Var = this.B0;
        if (g16Var != null) {
            g16Var.v();
            this.B0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (gj7.w1(this.currentAccount).K4() || b6f.h(this.currentAccount).p()) ? false : true;
        final nm0 V2 = this.T.V2();
        final g16 L = g16.L(this, view);
        L.h0 = true;
        g16 M = L.M();
        M.b(R.drawable.ic_ab_back, ki6.M0(2131753710, null), new dp1(L, (byte) 7), false);
        M.k();
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, ki6.M0(2131753983, null), new Runnable(this) { // from class: jo9
            public final /* synthetic */ xo9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                g16 g16Var2 = L;
                nm0 nm0Var = V2;
                xo9 xo9Var = this.b;
                switch (b3) {
                    case 0:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        break;
                    case 1:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        break;
                    case 2:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        break;
                    case 3:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        break;
                    case 4:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        break;
                    default:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        final byte b3 = 2;
        M.B().a.setTextSize(1, fna.S0 + 2);
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, ki6.M0(2131753982, null), new Runnable(this) { // from class: jo9
            public final /* synthetic */ xo9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                g16 g16Var2 = L;
                nm0 nm0Var = V2;
                xo9 xo9Var = this.b;
                switch (b32) {
                    case 0:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        break;
                    case 1:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        break;
                    case 2:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        break;
                    case 3:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        break;
                    case 4:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        break;
                    default:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fna.S0 + 1);
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, ki6.M0(2131753981, null), new Runnable(this) { // from class: jo9
            public final /* synthetic */ xo9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                g16 g16Var2 = L;
                nm0 nm0Var = V2;
                xo9 xo9Var = this.b;
                switch (b32) {
                    case 0:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        break;
                    case 1:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        break;
                    case 2:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        break;
                    case 3:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        break;
                    case 4:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        break;
                    default:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fna.S0);
        final byte b4 = 3;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, ki6.M0(2131753980, null), new Runnable(this) { // from class: jo9
            public final /* synthetic */ xo9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                g16 g16Var2 = L;
                nm0 nm0Var = V2;
                xo9 xo9Var = this.b;
                switch (b32) {
                    case 0:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        break;
                    case 1:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        break;
                    case 2:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        break;
                    case 3:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        break;
                    case 4:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        break;
                    default:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fna.S0 - 1);
        final byte b5 = 4;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, ki6.M0(2131753979, null), new Runnable(this) { // from class: jo9
            public final /* synthetic */ xo9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                g16 g16Var2 = L;
                nm0 nm0Var = V2;
                xo9 xo9Var = this.b;
                switch (b32) {
                    case 0:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        break;
                    case 1:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        break;
                    case 2:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        break;
                    case 3:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        break;
                    case 4:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        break;
                    default:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fna.S0 - 2);
        final byte b6 = 5;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, ki6.M0(2131753978, null), new Runnable(this) { // from class: jo9
            public final /* synthetic */ xo9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b6;
                g16 g16Var2 = L;
                nm0 nm0Var = V2;
                xo9 xo9Var = this.b;
                switch (b32) {
                    case 0:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        g16Var2.v();
                        break;
                    case 1:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        g16Var2.v();
                        break;
                    case 2:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        g16Var2.v();
                        break;
                    case 3:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        g16Var2.v();
                        break;
                    case 4:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        g16Var2.v();
                        break;
                    default:
                        xo9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        g16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, fna.S0 - 3);
        boolean z2 = V2 != null && mq9.H3(V2.b);
        vo9 vo9Var = new vo9(context, R.drawable.iv_h);
        vo9Var.a(z);
        int i = aje.A8;
        vo9Var.d = i;
        L.i(z2, 0, vo9Var, ki6.M0(2131753984, null), new d30(L, M, (byte) 10));
        L.B().a.setTypeface(nm.o());
        L.B().setPadding(nm.M(ki6.a0 ? 18.0f : 9.0f), 0, nm.M(ki6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, ki6.M0(2131753941, null), new eo9(this, V2, b5));
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, ki6.M0(2131753949, null), new eo9(this, V2, (byte) 5));
        boolean z3 = V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote);
        vo9 vo9Var2 = new vo9(context, R.drawable.iv_pullquote);
        vo9Var2.a(z);
        vo9Var2.d = i;
        L.i(z3, 0, vo9Var2, ki6.M0(2131753950, null), new eo9(this, V2, b2));
        L.B().setPadding(nm.M(ki6.a0 ? 18.0f : 9.0f), 0, nm.M(ki6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, ki6.M0(2131754008, null), new eo9(this, V2, b3));
        boolean z4 = V2 != null && (V2.b instanceof TL_iv.pageBlockFooter);
        vo9 vo9Var3 = new vo9(context, R.drawable.iv_footer);
        vo9Var3.a(z);
        vo9Var3.d = i;
        L.i(z4, 0, vo9Var3, ki6.M0(2131753985, null), new eo9(this, V2, b4));
        L.B().setPadding(nm.M(ki6.a0 ? 18.0f : 9.0f), 0, nm.M(ki6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.B0 = L;
    }

    public final void t0() {
        aq9 aq9Var = this.T.y3;
        if (aq9Var != null && aq9Var.w()) {
            w0();
        } else {
            new xm9(this.currentAccount, getResourceProvider(), new mo9(this, (byte) 0), getParentActivity()).show();
        }
    }

    public final void u0(xa7 xa7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, xa7 xa7Var2, xa7 xa7Var3, pv1 pv1Var, boolean z, int i, int i2, fda fdaVar, long j2) {
        int i3 = this.currentAccount;
        if (xa7Var == null) {
            vfa.Q(j5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, xa7Var2, xa7Var3, pv1Var, z, i, i2, fdaVar, 0L, j2, 0L);
            return;
        }
        j5 a = j5.a(i3);
        yv1 yv1Var = this.N;
        is3 is3Var = vfa.M;
        if (arrayList.isEmpty()) {
            return;
        }
        ylc ylcVar = new ylc();
        int i4 = 0;
        ylcVar.rtl = false;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
            if (pageBlock != null) {
                ylcVar.blocks.add(pageBlock);
            }
        }
        if (ylcVar.blocks.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            ylcVar.photos.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            ylcVar.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<TL_iv.PageBlock> arrayList5 = ylcVar.blocks;
        int size2 = arrayList5.size();
        while (i4 < size2) {
            TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
            i4++;
            vfa.j(pageBlock2, identityHashMap);
        }
        vfa.B(a.a).u(xa7Var, ylcVar, arrayList4, yv1Var, false);
    }

    public final /* synthetic */ void v0() {
        if (b6f.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new lt8((e) this, 43, true));
    }

    public final void w0() {
        dq9 l2 = this.T.l2();
        if (l2 != null) {
            ylc a = l2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.k1(a);
            a1Var.e2 = new mg2(l2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean x0(View view) {
        yv1 yv1Var = this.N;
        if (yv1Var != null && this.r == null && !yv1Var.f8() && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> e3 = this.T.e3();
            if (!e3.isEmpty()) {
                vc7 vc7Var = this.S0;
                if (vc7Var != null) {
                    vc7Var.f(false);
                    this.S0 = null;
                }
                vc7 vc7Var2 = new vc7(getParentActivity(), getResourceProvider());
                this.S0 = vc7Var2;
                byte b = 5;
                vc7Var2.setOnDismissListener(new ri8(this, b));
                long a = this.N.a();
                xa7 xa7Var = this.N.K5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = gj7.w1(this.currentAccount).C1(a);
                tL_message.from_id = gj7.w1(this.currentAccount).C1(b6f.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                ylc ylcVar = new ylc();
                tL_message.rich_message = ylcVar;
                ylcVar.blocks = e3;
                ylcVar.photos = this.T.G2();
                tL_message.rich_message.documents = this.T.D2();
                if (xa7Var != null && !xa7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = xa7Var.j1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                xa7 xa7Var2 = new xa7(this.currentAccount, tL_message, false, false);
                if (xa7Var != null && !xa7Var.p) {
                    xa7Var2.C = xa7Var;
                }
                xa7Var2.B0 = true;
                xa7Var2.c3 = Boolean.TRUE;
                xa7Var2.o0(null);
                xa7Var2.w1 = true;
                this.S0.r(ss6.t(xa7Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                e02 s = this.S0.s(this.C0, true, new fo9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new wo9(aje.Z(nm.M(22.0f), getThemedColor(aje.xi))));
                    vc7 vc7Var3 = this.S0;
                    int M = nm.M(44.0f);
                    vc7Var3.s0 = true;
                    vc7Var3.b0 = M;
                }
                g16 K = g16.K(this, this.C0);
                boolean D = n6f.D(this.N.i());
                if (this.N.T4()) {
                    K.b(R.drawable.msg_calendar2, ki6.M0(D ? 2131745070 : 2131745421, null), new tu((Object) this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, ki6.M0(2131745142, null), new go9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, ki6.M0(2131745139, null), new go9(this, (byte) 6), false);
                }
                K.b0();
                this.S0.q(K);
                this.S0.show();
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                return true;
            }
        }
        return false;
    }

    public final void y0(int i, int i2) {
        mq9 mq9Var = this.T;
        mq9Var.n4 = mq9Var.V2();
        v22 v22Var = new v22(getParentActivity(), this, false, false, true, getResourceProvider());
        v22Var.g3 = new ck9(this, v22Var, (byte) 1);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.D0();
        v22Var.X0(1, true);
        v22Var.Z(i);
        v22Var.y4 = new oo9(this, v22Var);
        v22Var.c1 = new oo9(this, v22Var);
        v22Var.b1 = new po9(this, v22Var);
        v22Var.v0();
        if (i2 != 0) {
            v22Var.I0(i2);
        }
        v22Var.u(true, false);
        v22Var.show();
    }

    public xo9(Editable editable) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new go9(this, (byte) 0);
        this.a = editable;
    }

    public xo9(String str) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new go9(this, (byte) 0);
        this.f = str;
    }
}
