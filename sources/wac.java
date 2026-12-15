// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wac extends FrameLayout implements qv7 {
    public static final /* synthetic */ int r0 = 0;
    public final FrameLayout E;
    public final View F;
    public final View G;
    public int H;
    public int I;
    public int J;
    public ValueAnimator K;
    public long L;
    public String M;
    public final ArrayList N;
    public int O;
    public mac P;
    public c9c Q;
    public boolean R;
    public final wyb S;
    public final wy0 T;
    public final ArrayList U;
    public long V;
    public Boolean W;
    public final int a;
    public float a0;
    public final long b;
    public ValueAnimator b0;
    public final boolean c;
    public boolean c0;
    public final boolean d;
    public float d0;
    public final cyb e;
    public float e0;
    public final kt1 f;
    public boolean f0;
    public boolean g0;
    public final m09 h;
    public float h0;
    public VelocityTracker i0;
    public boolean j0;
    public ValueAnimator k0;
    public final TextPaint l0;
    public final HashMap m0;
    public final ImageView n;
    public final TextPaint n0;
    public final TextPaint o0;
    public final TextPaint p0;
    public final TextPaint q0;
    public final gg9 r;
    public final rac s;
    public final EditText w;
    public final Paint x;
    public float y;

    public wac(Activity activity, int i, long j, cyb cybVar, final kt1 kt1Var) {
        super(activity);
        int i2;
        boolean z;
        boolean z2;
        String str;
        String M0;
        this.x = new Paint();
        this.H = -1;
        this.J = bm.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setTypeface(bm.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(bm.M(16.0f));
        textPaint2.setTypeface(bm.o());
        textPaint3.setTextSize(bm.M(13.0f));
        textPaint4.setTextSize(bm.M(15.0f));
        ss9.o(textPaint5, bm.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = cybVar;
        this.f = kt1Var;
        TLRPC.Chat M02 = oj7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = bf2.p0(M02);
        this.c = p0;
        boolean z3 = j == ilc.h(i).e();
        this.d = z3;
        setWillNotDraw(false);
        byte b = 19;
        m09 m09Var = new m09(activity, b);
        this.h = m09Var;
        m09Var.setElevation(bm.M(9.0f));
        m09Var.setOutlineProvider(new sj(b));
        m09Var.setClipToOutline(true);
        m09Var.setOnTouchListener(new y52((byte) 28));
        addView(m09Var, l3f.e(uv7.K4, -1, 53));
        int i3 = bm.m;
        oj7 s1 = oj7.s1(i);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(20.0f));
        ad0 ad0Var = new ad0((cyb) null);
        if (z3) {
            ad0Var.f(1);
            ad0Var.p = 0.75f;
            mf0Var.setImageDrawable(ad0Var);
            String M03 = ki6.M0(2131745541, null);
            i2 = i3;
            M0 = ki6.G(s1.F1().j.size(), "Chats", new Object[0]);
            z = p0;
            z2 = z3;
            str = M03;
        } else {
            i2 = i3;
            z = p0;
            z2 = z3;
            if (p0) {
                TLRPC.Chat M04 = M02 != null ? s1.M0(Long.valueOf(M02.linked_monoforum_id)) : null;
                M04 = M04 == null ? M02 : M04;
                if (M04 != null) {
                    ad0Var.p(M04);
                    mf0Var.g(M04, ad0Var);
                    str = M04.title;
                } else {
                    str = "";
                }
                M0 = ki6.M0(2131743541, null);
            } else if (M02 != null) {
                ad0Var.p(M02);
                mf0Var.g(M02, ad0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                M0 = i4 > 0 ? ki6.H(',', "Members", i4) : ki6.M0(2131743554, null);
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 != null) {
                    ad0Var.q(X1);
                    mf0Var.g(X1, ad0Var);
                    str = wlc.r(X1);
                } else {
                    str = "";
                }
                M0 = ki6.M0(2131743554, null);
            }
        }
        nib nibVar = new nib(activity);
        int i5 = gyb.A6;
        boolean z4 = z;
        boolean z5 = z2;
        nibVar.setBackground(gyb.V(gyb.p1(0.06f, gyb.u0(i5, cybVar)), 24, 24));
        final byte b2 = 0;
        nibVar.setOnClickListener(new View.OnClickListener() { // from class: nac
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                kt1 kt1Var2 = kt1Var;
                switch (b3) {
                    case 0:
                        gw1 gw1Var = kt1Var2.a;
                        gw1Var.n0.d();
                        if (gw1Var.Z7()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", gw1Var.getUserConfig().e());
                            gw1Var.presentFragment(new zs6(bundle, null));
                            break;
                        } else {
                            boolean p02 = bf2.p0(gw1Var.e);
                            TLRPC.Chat chat = gw1Var.e;
                            if (p02) {
                                gw1Var.presentFragment(ProfileActivity.b3(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                gw1Var.presentFragment(ProfileActivity.b3(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = gw1Var.f;
                                if (user != null) {
                                    gw1Var.presentFragment(ProfileActivity.b3(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        gw1 gw1Var2 = kt1Var2.a;
                        t7 t7Var = gw1Var2.j0;
                        if (t7Var != null && gw1Var2.n0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.B();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = gw1Var2.j0.getPopupLayout();
                            v06 L = v06.L(gw1Var2, view);
                            byte b4 = 1;
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof l8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof c8) {
                                        c8 c8Var = (c8) childAt;
                                        CharSequence text = c8Var.getTextView().getText();
                                        Drawable drawable = c8Var.getIconResId() == 0 ? c8Var.getImageView().getDrawable() : null;
                                        Drawable gb9Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new gb9(R.raw.boosts, bm.M(24.0f), bm.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = gw1Var2.t1;
                                        byte b5 = 8;
                                        if (r7Var == null || c8Var != r7Var.j) {
                                            if (c8Var.getTag() instanceof Integer) {
                                                int intValue = ((Integer) c8Var.getTag()).intValue();
                                                Drawable drawable2 = gb9Var;
                                                L.a(c8Var.getIconResId(), drawable2, text, null, gyb.z8, gyb.y8, new dn1(gw1Var2, intValue, b5));
                                                if (drawable2 instanceof gb9) {
                                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                    if (childAt2 instanceof c8) {
                                                        c8 c8Var2 = (c8) childAt2;
                                                        if (c8Var2.getImageView() instanceof jb9) {
                                                            jb9 jb9Var = (jb9) c8Var2.getImageView();
                                                            jb9Var.setAnimation((gb9) drawable2);
                                                            jb9Var.d();
                                                        }
                                                    }
                                                }
                                            } else {
                                                L.a(c8Var.getIconResId(), gb9Var, text, null, gyb.z8, gyb.y8, new hp1(c8Var, b4));
                                            }
                                        } else if (gw1Var2.getMessagesController().p2(gw1Var2.l6, gw1Var2.c(), null)) {
                                            L.b(c8Var.getIconResId(), text, new oo1(gw1Var2, (byte) 9), false);
                                        } else {
                                            L.b(c8Var.getIconResId(), text, new hk1(gw1Var2, L, b5), false);
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view.getHeight());
                            L.c0();
                            break;
                        }
                        break;
                }
            }
        });
        m09Var.addView(nibVar, l3f.f(48.0f, -1, 51, bm.M(6.0f), i2 - bm.M(1.0f), bm.M(52.0f), 0));
        nibVar.addView(mf0Var, l3f.f(40.0f, 40, 51, bm.M(6.0f), bm.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int u0 = gyb.u0(i5, cybVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        final byte b3 = 1;
        imageView.setBackground(gyb.c0(gyb.p1(0.06f, gyb.u0(i5, cybVar)), 1, -1));
        imageView.setContentDescription(ki6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: nac
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                kt1 kt1Var2 = kt1Var;
                switch (b32) {
                    case 0:
                        gw1 gw1Var = kt1Var2.a;
                        gw1Var.n0.d();
                        if (gw1Var.Z7()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", gw1Var.getUserConfig().e());
                            gw1Var.presentFragment(new zs6(bundle, null));
                            break;
                        } else {
                            boolean p02 = bf2.p0(gw1Var.e);
                            TLRPC.Chat chat = gw1Var.e;
                            if (p02) {
                                gw1Var.presentFragment(ProfileActivity.b3(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                gw1Var.presentFragment(ProfileActivity.b3(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = gw1Var.f;
                                if (user != null) {
                                    gw1Var.presentFragment(ProfileActivity.b3(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        gw1 gw1Var2 = kt1Var2.a;
                        t7 t7Var = gw1Var2.j0;
                        if (t7Var != null && gw1Var2.n0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.B();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = gw1Var2.j0.getPopupLayout();
                            v06 L = v06.L(gw1Var2, view);
                            byte b4 = 1;
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof l8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof c8) {
                                        c8 c8Var = (c8) childAt;
                                        CharSequence text = c8Var.getTextView().getText();
                                        Drawable drawable = c8Var.getIconResId() == 0 ? c8Var.getImageView().getDrawable() : null;
                                        Drawable gb9Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new gb9(R.raw.boosts, bm.M(24.0f), bm.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = gw1Var2.t1;
                                        byte b5 = 8;
                                        if (r7Var == null || c8Var != r7Var.j) {
                                            if (c8Var.getTag() instanceof Integer) {
                                                int intValue = ((Integer) c8Var.getTag()).intValue();
                                                Drawable drawable2 = gb9Var;
                                                L.a(c8Var.getIconResId(), drawable2, text, null, gyb.z8, gyb.y8, new dn1(gw1Var2, intValue, b5));
                                                if (drawable2 instanceof gb9) {
                                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                    if (childAt2 instanceof c8) {
                                                        c8 c8Var2 = (c8) childAt2;
                                                        if (c8Var2.getImageView() instanceof jb9) {
                                                            jb9 jb9Var = (jb9) c8Var2.getImageView();
                                                            jb9Var.setAnimation((gb9) drawable2);
                                                            jb9Var.d();
                                                        }
                                                    }
                                                }
                                            } else {
                                                L.a(c8Var.getIconResId(), gb9Var, text, null, gyb.z8, gyb.y8, new hp1(c8Var, b4));
                                            }
                                        } else if (gw1Var2.getMessagesController().p2(gw1Var2.l6, gw1Var2.c(), null)) {
                                            L.b(c8Var.getIconResId(), text, new oo1(gw1Var2, (byte) 9), false);
                                        } else {
                                            L.b(c8Var.getIconResId(), text, new hk1(gw1Var2, L, b5), false);
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view.getHeight());
                            L.c0();
                            break;
                        }
                        break;
                }
            }
        });
        m09Var.addView(imageView, l3f.f(40.0f, 40, 53, 0, bm.M(3.0f) + i2, bm.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(gyb.u0(i5, cybVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        nibVar.addView(textView, l3f.f(-2.0f, -1, 51, bm.M(58.0f), bm.M(7.0f), bm.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = gyb.s6;
        textView2.setTextColor(gyb.u0(i6, cybVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        nibVar.addView(textView2, l3f.f(-2.0f, -1, 51, bm.M(58.0f), bm.M(26.0f), bm.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new pac(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(R.drawable.outline_header_search);
        imageView2.setColorFilter(new PorterDuffColorFilter(gyb.u0(i6, cybVar), mode));
        frameLayout.addView(imageView2, l3f.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(ki6.M0(2131745476, null));
        editText.setHintTextColor(gyb.u0(i6, cybVar));
        editText.setTextColor(gyb.u0(i5, cybVar));
        byte b4 = 22;
        editText.addTextChangedListener(new sm6(this, b4));
        frameLayout.addView(editText, l3f.d(-1, -1.0f, uv7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        m09Var.addView(frameLayout, l3f.f(48.0f, -1, 51, bm.M(12.0f) - M, (bm.M(56.0f) + i2) - M, bm.M(8.0f) - M, 0));
        gg9 gg9Var = new gg9(activity, cybVar);
        this.r = gg9Var;
        gg9Var.setLayoutManager(new qb6());
        gg9Var.setPadding(0, bm.M(4.0f), 0, bm.M(8.0f));
        gg9Var.setClipToPadding(false);
        gg9Var.setVerticalScrollBarEnabled(false);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        f73 f73Var = f73.h;
        ve3Var.i = f73Var;
        ve3Var.n(350L);
        ve3Var.d = (short) 160;
        gg9Var.setItemAnimator(ve3Var);
        gg9Var.setSelectorRadius(bm.M(16.0f));
        gg9Var.setSelectorDrawableColor(gyb.p1(0.06f, gyb.u0(i5, cybVar)));
        rac racVar = new rac(this);
        this.s = racVar;
        gg9Var.setAdapter(racVar);
        gg9Var.setOnItemClickListener(new l0(this, kt1Var, b4));
        gg9Var.setOnItemLongClickListener((wf9) new a1a(this, kt1Var, (byte) 19));
        gg9Var.k(new qac(this, i, j));
        m09Var.addView(gg9Var, l3f.f(-1.0f, -1, uv7.D1, bm.M(8.0f), bm.M(100.0f) + i2, bm.M(8.0f), 0));
        wyb wybVar = new wyb(activity, cybVar, (byte) 13);
        this.S = wybVar;
        wybVar.setLayoutManager(new qb6(0, false));
        wybVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        wybVar.setClipToPadding(false);
        wybVar.setHorizontalScrollBarEnabled(false);
        wybVar.setOverScrollMode(2);
        ve3 ve3Var2 = new ve3();
        ve3Var2.m = false;
        ve3Var2.C = false;
        ve3Var2.o(f73Var);
        ve3Var2.n(320L);
        wybVar.setItemAnimator(ve3Var2);
        wy0 wy0Var = new wy0(this, (byte) 11);
        this.T = wy0Var;
        wybVar.setAdapter(wy0Var);
        wybVar.setOnItemClickListener(new jc9(this, (byte) 27));
        wybVar.setVisibility(8);
        m09Var.addView(wybVar, l3f.f(36.0f, -1, 51, 0, bm.M(100.0f) + i2, 0, 0));
        int i7 = gyb.X5;
        int u02 = gyb.u0(i7, cybVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u02, hp2.o(u02, 0)}));
        m09Var.addView(view, l3f.f(bm.M(16.0f), -1, 51, 0, bm.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u02, hp2.o(u02, 0)}));
        m09Var.addView(view2, l3f.e(-1, 24, 87));
        this.F = view;
        o();
        TLRPC.User X12 = j > 0 ? oj7.s1(i).X1(Long.valueOf(j)) : null;
        if (!z4 && !z5 && ((M02 != null && bf2.w(15, M02)) || wlc.x(X12))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(bm.M(25.0f));
            gradientDrawable.setColor(hp2.o(u02, uv7.A3));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(bm.M(2.0f));
            frameLayout2.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(bm.o());
            int i8 = gyb.Bi;
            textView3.setTextColor(gyb.u0(i8, cybVar));
            textView3.setText(ki6.M0(2131747962, null));
            textView3.setGravity(17);
            textView3.setPadding(bm.M(20.0f), 0, bm.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(bm.M(8.0f));
            Drawable mutate = activity.getDrawable(R.drawable.filled_topic_new_24).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(gyb.u0(i8, cybVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(gyb.Y(bm.M(22.0f), gyb.u0(gyb.xi, cybVar)));
            v9f.a(textView3);
            textView3.setOnClickListener(new msb(this, kt1Var, (byte) 5));
            frameLayout2.addView(textView3, l3f.c(44.0f, -2));
            m09Var.addView(frameLayout2, l3f.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        m09Var.setBackgroundColor(gyb.u0(i7, cybVar));
        setProgress(0.0f);
    }

    private int getPanelWidth() {
        return this.J + this.I;
    }

    private void setTagsShown(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, z ? 1.0f : 0.0f);
        this.b0 = ofFloat;
        ofFloat.addUpdateListener(new kac(this, (byte) 1));
        this.b0.addListener(new oac(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(f73.h);
        this.b0.start();
    }

    public final void a(float f, float f2) {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        float f3 = this.y;
        if (f3 == f) {
            setProgress(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new kac(this, (byte) 2));
        this.K.addListener(new oac(this, (byte) 2));
        this.K.setDuration(Math.abs(f2) > ((float) bm.M(300.0f)) ? (long) Math.max(150.0f, Math.min(320.0f, ((Math.abs(f - this.y) * getPanelWidth()) / Math.abs(f2)) * 1000.0f * 2.0f)) : 320L);
        this.K.setInterpolator(f73.h);
        this.K.start();
    }

    public final void b(float f) {
        wyb wybVar = this.S;
        int childCount = wybVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wybVar.getChildAt(i);
            float U1 = bm.U1(0.6f, 1.0f, f);
            childAt.setScaleX(U1);
            childAt.setScaleY(U1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        mac macVar = this.P;
        if (macVar != null) {
            bm.r(macVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        bm.w1(this.w);
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.v5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else {
            if (i == 2) {
                n();
                return;
            }
            if (i == uv7.j3) {
                if (this.d) {
                    n();
                }
            } else if (i == uv7.n4) {
                bm.e0(this.r, new jn0((byte) 12));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = gyb.p1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(p1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        kt1 kt1Var = this.f;
        if (kt1Var != null && this.y > 0.0f) {
            kt1Var.a.z6(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = true;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked != 1 && actionMasked != 3) {
            return dispatchTouchEvent;
        }
        this.c0 = false;
        setVisibility(this.y <= 0.0f ? 8 : 0);
        return dispatchTouchEvent;
    }

    public final TLObject e(sac sacVar) {
        long n;
        oj7 s1 = oj7.s1(this.a);
        m2a m2aVar = sacVar.b;
        if (m2aVar != null) {
            n = m2aVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = sacVar.a;
            if (tL_forumTopic == null || !this.c) {
                return null;
            }
            n = si3.n(tL_forumTopic.from_id);
        }
        return n >= 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        oj7 s1 = oj7.s1(i);
        if (j == ilc.h(i).e()) {
            return ki6.M0(2131748014, null);
        }
        if (j == 2666000) {
            return ki6.M0(2131754237, null);
        }
        if (j >= 0) {
            return wlc.r(s1.X1(Long.valueOf(j)));
        }
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        return M0 != null ? M0.title : "";
    }

    public final boolean g() {
        return (this.d || this.c || this.b >= 0) ? false : true;
    }

    public int getContentWidth() {
        return this.J;
    }

    public float getProgress() {
        return this.y;
    }

    public final boolean h() {
        return (this.V == 0 && this.W == null) ? false : true;
    }

    public final boolean i() {
        if (this.d || this.c) {
            return false;
        }
        return !TextUtils.isEmpty(this.M) || h();
    }

    public final void j() {
        if (this.P == null && this.O == 0 && !this.R && i()) {
            String str = this.M;
            long j = this.V;
            Boolean bool = this.W;
            d9c d9cVar = oj7.s1(this.a).j4;
            long j2 = -this.b;
            c9c c9cVar = this.Q;
            lac lacVar = new lac(this, str, j, bool);
            d9cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = d9cVar.getMessagesController().j1(-j2);
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            tL_messages_getForumTopics.q = str;
            tL_messages_getForumTopics.icon_emoji_id = j != 0 ? Long.valueOf(j) : null;
            tL_messages_getForumTopics.closed = bool;
            if (c9cVar != null) {
                tL_messages_getForumTopics.offset_date = c9cVar.a;
                tL_messages_getForumTopics.offset_id = c9cVar.b;
                tL_messages_getForumTopics.offset_topic = c9cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = d9cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new gf7((Object) d9cVar, j2, (Object) lacVar, (byte) 19));
        }
    }

    public final boolean k(sac sacVar) {
        if (!h()) {
            return true;
        }
        TLRPC.TL_forumTopic tL_forumTopic = sacVar.a;
        if (tL_forumTopic == null) {
            return false;
        }
        long j = this.V;
        if (j != 0 && tL_forumTopic.icon_emoji_id != j) {
            return false;
        }
        Boolean bool = this.W;
        return bool == null || tL_forumTopic.closed == bool.booleanValue();
    }

    public final void l(boolean z) {
        c();
        this.N.clear();
        this.Q = null;
        this.R = false;
        if (i()) {
            mac macVar = new mac(this, (byte) 0);
            this.P = macVar;
            bm.g3(macVar, z ? 350L : 0L);
        }
    }

    public final boolean m(sac sacVar) {
        String str;
        m2a m2aVar = sacVar.b;
        String str2 = "";
        if (m2aVar != null) {
            String f = f(m2aVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(sacVar);
            if (e instanceof TLRPC.User) {
                str2 = wlc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = sacVar.a;
                if (tL_forumTopic != null && (str = tL_forumTopic.title) != null) {
                    str2 = str;
                }
            }
        }
        return str2.toLowerCase().contains(this.M);
    }

    public final void n() {
        float f;
        boolean z;
        ArrayList l;
        boolean z2;
        String str;
        float f2;
        ArrayList arrayList;
        boolean z3;
        int visibility = getVisibility();
        rac racVar = this.s;
        if (visibility == 0 || this.y > 0.0f || racVar.c.size() <= 0) {
            ArrayList arrayList2 = racVar.c;
            String str2 = racVar.d;
            wac wacVar = racVar.e;
            long j = wacVar.b;
            int i = wacVar.a;
            String str3 = wacVar.M;
            boolean z4 = wacVar.d;
            boolean z5 = TextUtils.equals(str2, str3) && wacVar.y > 0.0f && !arrayList2.isEmpty();
            racVar.d = wacVar.M;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            if (z4) {
                f = 0.0f;
                z = z5;
                l = null;
            } else {
                f = 0.0f;
                z = z5;
                l = oj7.s1(i).j4.l(-j);
            }
            if (z4) {
                z2 = z4;
                str = null;
            } else {
                wy0 wy0Var = wacVar.T;
                ArrayList arrayList4 = wacVar.U;
                if (wacVar.g()) {
                    f2 = f;
                    arrayList = (ArrayList) oj7.s1(i).j4.f.f(-j);
                } else {
                    f2 = f;
                    arrayList = null;
                }
                ArrayList arrayList5 = new ArrayList();
                z2 = z4;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        long longValue = ((Long) obj).longValue();
                        if (longValue != 0) {
                            ArrayList arrayList6 = arrayList;
                            tac tacVar = new tac();
                            tacVar.a = longValue;
                            arrayList5.add(tacVar);
                            arrayList = arrayList6;
                        }
                    }
                }
                if (wacVar.g()) {
                    boolean[] zArr = {false, true};
                    for (int i3 = 0; i3 < 2; i3++) {
                        boolean z6 = zArr[i3];
                        tac tacVar2 = new tac();
                        tacVar2.b = Boolean.valueOf(z6);
                        arrayList5.add(tacVar2);
                    }
                }
                if (arrayList5.isEmpty() && wacVar.h()) {
                    wacVar.V = 0L;
                    str = null;
                    wacVar.W = null;
                    wacVar.l(false);
                } else {
                    str = null;
                }
                ArrayList arrayList7 = new ArrayList(arrayList4);
                arrayList4.clear();
                arrayList4.addAll(arrayList5);
                if (arrayList7.isEmpty() || arrayList5.isEmpty() || wacVar.a0 <= f2) {
                    z3 = true;
                    wy0Var.f();
                } else {
                    ma maVar = new ma(arrayList7, arrayList5);
                    z3 = true;
                    t68.a(maVar, true).c(wy0Var);
                }
                wacVar.setTagsShown(arrayList4.isEmpty() ^ z3);
            }
            if (TextUtils.isEmpty(wacVar.M) && !wacVar.h()) {
                arrayList2.add(new sac(wacVar));
            }
            if (z2) {
                ArrayList arrayList8 = oj7.s1(i).F1().j;
                int size2 = arrayList8.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    sac sacVar = new sac(wacVar);
                    sacVar.b = (m2a) obj2;
                    if (!TextUtils.isEmpty(wacVar.M) && !wacVar.m(sacVar)) {
                        TLObject e = wacVar.e(sacVar);
                        String p = e instanceof TLRPC.User ? wlc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) e, false) : str;
                        if (p != null && p.toLowerCase().contains(wacVar.M)) {
                        }
                    }
                    arrayList2.add(sacVar);
                }
                racVar.E(arrayList3, z);
            } else {
                boolean z7 = z;
                HashSet hashSet = new HashSet();
                if (l != null) {
                    int size3 = l.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = l.get(i5);
                        i5++;
                        sac sacVar2 = new sac(wacVar);
                        sacVar2.a = (TLRPC.TL_forumTopic) obj3;
                        if (!TextUtils.isEmpty(wacVar.M) && !wacVar.m(sacVar2)) {
                            TLObject e2 = wacVar.e(sacVar2);
                            String p2 = e2 instanceof TLRPC.User ? wlc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) e2, false) : str;
                            if (p2 != null && p2.toLowerCase().contains(wacVar.M)) {
                            }
                        }
                        if (wacVar.k(sacVar2)) {
                            arrayList2.add(sacVar2);
                            hashSet.add(Long.valueOf(sacVar2.a()));
                        }
                    }
                }
                if (wacVar.i()) {
                    ArrayList arrayList9 = wacVar.N;
                    int size4 = arrayList9.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList9.get(i6);
                        i6++;
                        sac sacVar3 = new sac(wacVar);
                        sacVar3.a = (TLRPC.TL_forumTopic) obj4;
                        if (wacVar.k(sacVar3) && hashSet.add(Long.valueOf(sacVar3.a()))) {
                            arrayList2.add(sacVar3);
                        }
                    }
                }
                racVar.E(arrayList3, z7);
            }
            this.r.post(new mac(this, (byte) 1));
        }
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 == null || (view = this.G) == null) {
            return;
        }
        gg9 gg9Var = this.r;
        view2.setAlpha(Utilities.i(gg9Var.computeVerticalScrollOffset() / bm.M(16.0f), 1.0f, 0.0f));
        if (this.E != null) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(Utilities.i(((gg9Var.computeVerticalScrollRange() - gg9Var.computeVerticalScrollOffset()) - gg9Var.computeVerticalScrollExtent()) / bm.M(16.0f), 1.0f, 0.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        uv7.f(i).a(this, uv7.v5);
        uv7.f(i).a(this, 2);
        uv7.f(i).a(this, uv7.j3);
        uv7.e().a(this, uv7.n4);
        if (g()) {
            d9c d9cVar = oj7.s1(i).j4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = d9cVar.n;
            long j2 = -j;
            if (!d9cVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - d9cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = d9cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                d9cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new qx2(d9cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        uv7.f(i).n(this, uv7.v5);
        uv7.f(i).n(this, 2);
        uv7.f(i).n(this, uv7.j3);
        uv7.e().n(this, uv7.n4);
        c();
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
            this.f0 = false;
            this.g0 = true;
            this.h0 = this.y;
            VelocityTracker velocityTracker = this.i0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker obtain = VelocityTracker.obtain();
            this.i0 = obtain;
            obtain.addMovement(motionEvent);
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && this.g0) {
            VelocityTracker velocityTracker2 = this.i0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.d0;
            float y = motionEvent.getY() - this.e0;
            if (x > ViewConfiguration.get(getContext()).getScaledTouchSlop() && Math.abs(x) > Math.abs(y) * 1.5f) {
                this.f0 = true;
                this.d0 = motionEvent.getX();
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WeakHashMap weakHashMap = vrc.a;
        rdd a = orc.a(this);
        int i5 = a != null ? a.a.f(2).d : 0;
        if (i5 != this.H) {
            this.H = i5;
            gg9 gg9Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = bm.M(8.0f) + i5;
                view.getLayoutParams().height = bm.M(64.0f) + i5;
                gg9Var.setPadding(0, bm.M(4.0f), 0, bm.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = bm.M(24.0f) + i5;
                gg9Var.setPadding(0, bm.M(4.0f), 0, bm.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        gw1 gw1Var;
        t7 m7;
        a aVar;
        WeakHashMap weakHashMap = vrc.a;
        rdd a = orc.a(this);
        int i3 = 0;
        int i4 = a != null ? bm.I0(a, false).c : 0;
        int i5 = this.I;
        m09 m09Var = this.h;
        if (i4 != i5) {
            this.I = i4;
            m09Var.getLayoutParams().width = getPanelWidth();
            m09Var.setPadding(0, 0, i4, 0);
            m09Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        kt1 kt1Var = this.f;
        if (kt1Var != null && (m7 = (gw1Var = kt1Var.a).m7()) != null) {
            View view = (View) m7.getParent();
            aVar = ((e) gw1Var).actionBar;
            i3 = (int) ((aVar.getWidth() - ((m7.getWidth() / 2.0f) + (m7.getX() + view.getX()))) + bm.M(31.0f));
        }
        int max = Math.max(bm.M(200.0f), Math.min(bm.M(288.0f), (size - this.I) - i3));
        if (max != this.J) {
            this.J = max;
            m09Var.getLayoutParams().width = getPanelWidth();
            m09Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.y <= 0.0f) {
            return false;
        }
        VelocityTracker velocityTracker = this.i0;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            this.i0 = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
            this.f0 = false;
            this.h0 = this.y;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float x = motionEvent.getX() - this.d0;
                if (!this.f0 && Math.abs(x) > ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    this.f0 = true;
                    this.d0 = motionEvent.getX();
                    this.h0 = this.y;
                }
                if (this.f0) {
                    ValueAnimator valueAnimator = this.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.K = null;
                    }
                    setProgress(this.h0 - ((motionEvent.getX() - this.d0) / this.J));
                }
            }
            return true;
        }
        if (this.f0) {
            this.i0.computeCurrentVelocity(1000);
            settle(this.i0.getXVelocity());
        } else if (motionEvent.getActionMasked() == 1 && motionEvent.getX() < getWidth() - (getPanelWidth() * this.y)) {
            d();
        }
        this.f0 = false;
        this.g0 = false;
        this.i0.recycle();
        this.i0 = null;
        return true;
    }

    public void setCurrentTopic(long j) {
        this.L = j;
        this.s.f();
    }

    public void setMenuAvailable(boolean z) {
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public void setProgress(float f) {
        byte b = 0;
        boolean z = this.y <= 0.0f && f > 0.0f;
        this.y = Utilities.l(f);
        if (z && this.S != null) {
            ValueAnimator valueAnimator = this.k0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.j0 && this.b0 == null) {
                b(0.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.k0 = ofFloat;
                ofFloat.addUpdateListener(new kac(this, b));
                this.k0.addListener(new oac(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(f73.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            b = 8;
        }
        setVisibility(b);
        invalidate();
        kt1 kt1Var = this.f;
        if (kt1Var != null) {
            kt1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= bm.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (z) {
            return;
        }
        bm.w1(this.w);
    }
}
