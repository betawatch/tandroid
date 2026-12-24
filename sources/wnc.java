// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class wnc extends FrameLayout implements tw7, h0c {
    public final k0c E;
    public final ad0 F;
    public boolean G;
    public Object H;
    public CharSequence I;
    public CharSequence J;
    public int K;
    public boolean L;
    public String M;
    public String N;
    public int O;
    public TLRPC.FileLocation P;
    public final int Q;
    public int R;
    public int S;
    public boolean T;
    public final u92 U;
    public long V;
    public boolean W;
    public final vc0 a;
    public boolean a0;
    public final xxa b;
    public boolean b0;
    public final xxa c;
    public final ImageView d;
    public final yi2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final om w;
    public final om x;
    public ImageView y;

    public wnc(int i, int i2, k0c k0cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.Q = znc.t0;
        this.U = new u92(this);
        this.E = k0cVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            xu2.s(textView, p0c.Bi, k0cVar, 1, 14.0f);
            textView.setBackground(g0c.f(p0c.xi, 14.0f));
            textView.setText(wi6.M0(2131754479, null));
            textView.setPadding(bm.M(17.0f), 0, bm.M(17.0f), 0);
            boolean z3 = wi6.a0;
            addView(textView, n6f.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((vu8.e(textView, textView.getPaint()) + bm.M(48.0f)) / bm.p);
        } else {
            i3 = 0;
        }
        this.R = p0c.u0(p0c.s6, k0cVar);
        this.S = p0c.u0(p0c.Rl, k0cVar);
        this.F = new ad0((k0c) null);
        vc0 vc0Var = new vc0((byte) 10, context, this);
        this.a = vc0Var;
        vc0Var.setRoundRadius(bm.M(24.0f));
        boolean z4 = wi6.a0;
        addView(vc0Var, n6f.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        xxa xxaVar = new xxa(context);
        this.b = xxaVar;
        r1c.W(xxaVar, p0c.A6, k0cVar);
        xxaVar.setTypeface(bm.o());
        xxaVar.setTextSize(16);
        xxaVar.setGravity((wi6.a0 ? 5 : 3) | 48);
        boolean z5 = wi6.a0;
        int i6 = (z5 ? 5 : 3) | 48;
        if (z5) {
            i4 = (i2 == 2 ? 18 : 0) + 28 + i3;
        } else {
            i4 = i + 64;
        }
        float f = i4;
        if (z5) {
            i5 = i + 64;
        } else {
            i5 = (i2 != 2 ? 0 : 18) + 28 + i3;
        }
        addView(xxaVar, n6f.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new om(bm.M(20.0f), xxaVar);
        this.x = new om(bm.M(20.0f), xxaVar);
        xxa xxaVar2 = new xxa(context);
        this.c = xxaVar2;
        xxaVar2.setTextSize(15);
        xxaVar2.setGravity((wi6.a0 ? 5 : 3) | 48);
        boolean z6 = wi6.a0;
        addView(xxaVar2, n6f.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = p0c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i7, k0cVar, mode);
        imageView.setVisibility(8);
        boolean z7 = wi6.a0;
        addView(imageView, n6f.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = wi6.a0;
            addView(checkBoxSquare, n6f.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            yi2 yi2Var = new yi2(21, k0cVar, context);
            this.e = yi2Var;
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            yi2Var.b(-1, p0c.X5, p0c.e7);
            boolean z9 = wi6.a0;
            addView(yi2Var, n6f.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            r1c.s(imageView2, p0c.xi, k0cVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = wi6.a0;
            addView(imageView2, n6f.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            bdf.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            r1c.X(textView2, p0c.di, k0cVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = wi6.a0;
            addView(textView2, n6f.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? p0c.mi : z ? p0c.li : (z3 && TextUtils.isEmpty(str)) ? p0c.xi : p0c.Wd;
        k0c k0cVar = this.E;
        int u0 = p0c.u0(i, k0cVar);
        r1c.X(textView, i, k0cVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(bm.M(6.0f), bm.M(0.66f), bm.M(6.0f), bm.M(1.0f));
            textView.setTranslationX(bm.M(6.0f));
            ShapeDrawable Z = p0c.Z(bm.M(32.0f), p0c.p1(0.12f, u0));
            n1c K = r1c.K(0.12f, i);
            textView.setBackground(Z);
            r1c.j(textView, Z, K, null, k0cVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(wi6.M0(2131754375, null));
            textView.setPadding(bm.M(6.0f), bm.M(0.66f), bm.M(6.0f), bm.M(1.0f));
            textView.setTranslationX(bm.M(6.0f));
            tx9 W = p0c.W(p0c.p1(0.12f, u0), bm.M(32.0f), bm.M(32.0f));
            n1c K2 = r1c.K(0.12f, i);
            textView.setBackground(W);
            r1c.j(textView, W, null, K2, k0cVar);
            textView.setOnClickListener(onClickListener);
        } else {
            textView.setText(str);
            textView.setPadding(0, 0, 0, 0);
            textView.setTranslationX(0.0f);
            textView.setBackground(null);
            textView.setOnClickListener(onClickListener);
        }
        textView.setVisibility((str != null || z3) ? 0 : 8);
        if (str == null && !z3) {
            h(0, false);
        } else {
            CharSequence text = textView.getText();
            h((int) Math.ceil(textView.getPaint().measureText(text, 0, text.length())), false);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.Rl));
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.e7));
        hashSet.add(Integer.valueOf(p0c.mi));
        hashSet.add(Integer.valueOf(p0c.li));
        hashSet.add(Integer.valueOf(p0c.Wd));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        vc0 vc0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vc0Var.getLayoutParams();
        layoutParams.leftMargin = bm.M(wi6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = bm.M(wi6.a0 ? i + 7 : 0.0f);
        vc0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = wi6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = bm.M(i3);
        if (wi6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = bm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = bm.M(wi6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = bm.M(wi6.a0 ? i + 64 + i2 : 28.0f);
        yi2 yi2Var = this.e;
        if (yi2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) yi2Var.getLayoutParams();
            layoutParams4.leftMargin = bm.M(wi6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = bm.M(wi6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        yi2 yi2Var = this.e;
        if (yi2Var != null) {
            if (yi2Var.getVisibility() != 0) {
                yi2Var.setVisibility(0);
            }
            yi2Var.a(z, z2);
            return;
        }
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            if (checkBoxSquare.getVisibility() != 0) {
                checkBoxSquare.setVisibility(0);
            }
            checkBoxSquare.a(z, z2);
        } else {
            ImageView imageView = this.h;
            if (imageView != null) {
                imageView.setVisibility(z ? 0 : 8);
            }
        }
    }

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        xxa xxaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            xxaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && xxaVar != null) {
            try {
                charSequence = sy3.m(charSequence, xxaVar.getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
        }
        this.I = charSequence;
        this.G = !(obj instanceof String);
        this.H = obj;
        this.T = z;
        setWillNotDraw(!z);
        i(0);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            eu3.a(canvas, p0c.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(iz7 iz7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object Z1;
        boolean z2 = iz7Var.e;
        int i = this.Q;
        if (z2) {
            M0 = iz7Var.c <= 0 ? iz7Var.f ? wi6.M0(2131747633, null) : wi6.M0(2131747634, null) : wi6.M0(2131747638, null);
        } else {
            boolean z3 = iz7Var.b;
            int i2 = iz7Var.c;
            int i3 = iz7Var.a;
            int i4 = 2131747449;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747494;
                } else if (z3) {
                    M0 = wi6.M0(2131747511, null);
                }
                M0 = wi6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? wi6.M0(2131747511, null) : wi6.M0(2131747449, null) : currentTime < 3600 ? wi6.a0("WillUnmuteIn", null, 2131742239, wi6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? wi6.a0("WillUnmuteIn", null, 2131742239, wi6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? wi6.a0("WillUnmuteIn", null, 2131742239, wi6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = wi6.M0(2131747487, null);
            }
            if (iz7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (qi3.B(iz7Var.d)) {
            TLRPC.EncryptedChat a1 = pk7.u1(i).a1(Integer.valueOf((int) (iz7Var.d & 4294967295L)));
            if (a1 == null || (Z1 = pk7.u1(i).Z1(Long.valueOf(a1.user_id))) == null) {
                return;
            }
            d(Z1, charSequence, M0, false);
            return;
        }
        if (qi3.D(iz7Var.d)) {
            Object Z12 = pk7.u1(i).Z1(Long.valueOf(iz7Var.d));
            if (Z12 != null) {
                d(Z12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object M02 = pk7.u1(i).M0(Long.valueOf(-iz7Var.d));
        if (M02 != null) {
            d(M02, charSequence, M0, z);
        }
    }

    public final void g(int i, ykc ykcVar, boolean z) {
        CharSequence M0;
        long j = ykcVar.y;
        if (j > 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            String p = moc.p(Z1);
            if (Z1 != null) {
                d(Z1, null, !TextUtils.isEmpty(p) ? o40.j("@", p) : Z1.bot ? wi6.M0(2131753143, null) : Z1.contact ? wi6.M0(2131750748, null) : wi6.M0(2131750675, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(-j));
        if (M02 != null) {
            if (M02.participants_count != 0) {
                boolean V = bf2.V(M02);
                int i2 = M02.participants_count;
                M0 = V ? wi6.H(',', "Subscribers", i2) : wi6.H(',', "Members", i2);
            } else {
                M0 = !bf2.t0(M02) ? (!bf2.T(M02) || M02.megagroup) ? wi6.M0(2131748310, null) : wi6.M0(2131752290, null) : (!bf2.T(M02) || M02.megagroup) ? wi6.M0(2131748307, null) : wi6.M0(2131752279, null);
            }
            d(M02, null, M0, z);
        }
    }

    public Object getCurrentObject() {
        return this.H;
    }

    public long getDialogId() {
        return this.V;
    }

    public CharSequence getName() {
        return this.b.getText();
    }

    public final void h(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i > 0) {
            i += bm.M(6.0f);
        }
        if (wi6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (wi6.a0) {
                i4 = i;
                i = 0;
            } else {
                i4 = 0;
            }
            this.c.setPadding(i4, 0, i, 0);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0351  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.graphics.drawable.Drawable, boolean[], int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i(int i) {
        TLRPC.User user;
        TLRPC.Chat chat;
        TLRPC.FileLocation fileLocation;
        String str;
        ?? r10;
        mf0 mf0Var;
        ad0 ad0Var;
        boolean z;
        String str2;
        boolean z2;
        int i2;
        TLRPC.UserStatus userStatus;
        TextView textView;
        ImageView imageView;
        boolean z3;
        char c;
        String str3;
        boolean z4;
        TLRPC.FileLocation fileLocation2;
        this.V = 0L;
        this.W = false;
        Object obj = this.H;
        if (obj instanceof TLRPC.User) {
            user = (TLRPC.User) obj;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation3 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            this.V = user.id;
            fileLocation = fileLocation3;
            chat = null;
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat2 = (TLRPC.Chat) obj;
            TLRPC.ChatPhoto chatPhoto = chat2.photo;
            TLRPC.FileLocation fileLocation4 = chatPhoto != null ? chatPhoto.photo_small : null;
            this.V = chat2.id;
            this.W = bf2.Y(chat2);
            fileLocation = fileLocation4;
            chat = chat2;
            user = null;
        } else {
            user = null;
            chat = null;
            fileLocation = null;
        }
        String str4 = "";
        if (i != 0) {
            int i3 = pk7.w5;
            boolean z5 = (i & 2) != 0 && ((fileLocation2 = this.P) == null ? fileLocation != null : !(fileLocation != null && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id));
            if (user != null && !z5 && (i & 4) != 0) {
                TLRPC.UserStatus userStatus2 = user.status;
                if ((userStatus2 != null ? userStatus2.expires : 0) != this.O) {
                    z5 = true;
                }
            }
            if (z5 || this.I != null || this.N == null || (i & 1) == 0) {
                str3 = null;
                z4 = z5;
            } else {
                if (user != null) {
                    str3 = bm.G2(bm.E2(moc.r(user)));
                } else {
                    str3 = bm.G2(bm.E2(chat == null ? "" : chat.title));
                }
                z4 = z5;
                if (!str3.equals(this.N)) {
                    z4 = true;
                }
            }
            if (!z4) {
                return;
            } else {
                str = str3;
            }
        } else {
            str = null;
        }
        boolean z6 = this.H instanceof String;
        mf0 mf0Var2 = this.a;
        xxa xxaVar = this.c;
        xxa xxaVar2 = this.b;
        ad0 ad0Var2 = this.F;
        if (z6) {
            ((FrameLayout.LayoutParams) xxaVar2.getLayoutParams()).topMargin = bm.M(19.0f);
            String str5 = (String) this.H;
            str5.getClass();
            char c2 = 65535;
            switch (str5.hashCode()) {
                case -1716307998:
                    if (str5.equals("archived")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1237460524:
                    if (str5.equals("groups")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1197490811:
                    if (str5.equals("non_contacts")) {
                        c = 2;
                        c2 = c;
                        break;
                    }
                    break;
                case -567451565:
                    if (str5.equals("contacts")) {
                        c = 3;
                        c2 = c;
                        break;
                    }
                    break;
                case -268161860:
                    if (str5.equals("new_chats")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 3029900:
                    if (str5.equals("bots")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 3496342:
                    if (str5.equals("read")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 104264043:
                    if (str5.equals("muted")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 151051367:
                    if (str5.equals("existing_chats")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1432626128:
                    if (str5.equals("channels")) {
                        c2 = '\t';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    ad0Var2.f(11);
                    break;
                case 1:
                    ad0Var2.f(6);
                    break;
                case 2:
                    ad0Var2.f(5);
                    break;
                case 3:
                    ad0Var2.f(4);
                    break;
                case 4:
                    ad0Var2.f(24);
                    break;
                case 5:
                    ad0Var2.f(8);
                    break;
                case 6:
                    ad0Var2.f(10);
                    break;
                case 7:
                    ad0Var2.f(9);
                    break;
                case '\b':
                    ad0Var2.f(23);
                    break;
                case '\t':
                    ad0Var2.f(7);
                    break;
            }
            mf0Var2.p(null, "50_50", ad0Var2);
            this.J = "";
            ad0Var = ad0Var2;
            mf0Var = mf0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) xxaVar2.getLayoutParams()).topMargin = bm.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    ad0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.I;
                    int i4 = this.K;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        mf0Var = mf0Var2;
                        ad0Var = ad0Var2;
                        ad0Var.j(j, charSequence2, null, null);
                    } else {
                        mf0Var = mf0Var2;
                        long j2 = i4;
                        ad0Var = ad0Var2;
                        ad0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.L && moc.D(user)) {
                    xxaVar2.l(wi6.M0(2131745491, null), true);
                    xxaVar.l(null, false);
                    ad0Var2.f(1);
                    mf0Var2.n(null, "50_50", ad0Var2, user);
                    ((FrameLayout.LayoutParams) xxaVar2.getLayoutParams()).topMargin = bm.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                ad0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.O = userStatus3.expires;
                } else {
                    this.O = 0;
                }
            }
            ad0Var = ad0Var2;
            mf0Var = mf0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.I;
        k0c k0cVar = this.E;
        if (charSequence3 != null) {
            this.N = r10;
            String str6 = this.M;
            if (str6 != null) {
                charSequence3 = bm.y1(charSequence3, str6, k0cVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = sy3.m(charSequence3, xxaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                xxaVar2.l(charSequence3, z3);
            }
            z3 = false;
            xxaVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? moc.r(user) : bm.G2(bm.E2(str));
                this.N = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String G2 = bm.G2(bm.E2(str));
                this.N = G2;
                str2 = G2;
            } else {
                this.N = "";
                str2 = str4;
            }
            String str7 = this.M;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = bm.y1(str2, str7, k0cVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = sy3.m(charSequence4, xxaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                xxaVar2.l(charSequence4, z2);
            }
            z2 = false;
            xxaVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? qi3.c(user) : chat != null ? qi3.c(chat) : 0L;
        om omVar = this.w;
        if (c3 == 0) {
            omVar.g(r10, false);
            xxaVar2.setLeftDrawable((Drawable) r10);
        } else {
            omVar.j(c3, false);
            omVar.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar)));
            xxaVar2.setLeftDrawable(omVar);
        }
        int i5 = this.Q;
        if (user != null) {
            pk7.u1(i5);
            if (pk7.G2(user) && !pk7.u1(i5).P3()) {
                if (qi3.f(user.emoji_status) != 0) {
                    long f = qi3.f(user.emoji_status);
                    om omVar2 = this.x;
                    omVar2.j(f, false);
                    omVar2.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar)));
                    xxaVar2.i(omVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        unc uncVar = new unc(bm.M(14.0f), bm.M(14.0f), this.s);
                        this.s = uncVar;
                        r1c.x(this, uncVar, p0c.t9, k0cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    xxaVar2.i(this.s);
                }
                xxaVar2.setRightDrawableTopPadding(-bm.M(0.5f));
                if (this.J == null) {
                    xxaVar.setTextColor(this.R);
                    CharSequence charSequence5 = this.J;
                    String str8 = this.M;
                    if (str8 != null) {
                        charSequence5 = bm.y1(charSequence5, str8, k0cVar);
                    }
                    i2 = 0;
                    xxaVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    xxaVar.setTextColor(this.R);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        xxaVar.l(wi6.M0(2131752921, r10), false);
                    } else {
                        i2 = 0;
                        xxaVar.l(wi6.M0(2131752922, r10), false);
                    }
                } else if (user.id == znc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || pk7.u1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    xxaVar.setTextColor(this.S);
                    xxaVar.l(wi6.M0(2131747419, r10), false);
                } else {
                    xxaVar.setTextColor(this.R);
                    i2 = 0;
                    xxaVar.l(wi6.d0(i5, user, r10, r10), false);
                }
                imageView = this.d;
                if (imageView.getVisibility() != 0) {
                    imageView.setVisibility(8);
                    imageView.setImageResource(i2);
                } else {
                    imageView.getVisibility();
                }
                this.P = fileLocation;
                if (user == null) {
                    mf0Var.g(user, ad0Var);
                } else if (chat != null) {
                    mf0Var.g(chat, ad0Var);
                } else {
                    mf0Var.setImageDrawable(ad0Var);
                }
                mf0Var.setRoundRadius(!this.W ? bm.M(12.777778f) : (chat == null || !chat.forum) ? bm.M(24.0f) : bm.M(14.0f));
                r1c.W(xxaVar2, p0c.A6, k0cVar);
            }
        }
        xxaVar2.i(r10);
        xxaVar2.setRightDrawableTopPadding(0);
        if (this.J == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.P = fileLocation;
        if (user == null) {
        }
        mf0Var.setRoundRadius(!this.W ? bm.M(12.777778f) : (chat == null || !chat.forum) ? bm.M(24.0f) : bm.M(14.0f));
        r1c.W(xxaVar2, p0c.A6, k0cVar);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            checkBoxSquare.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.q4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.e().n(this, xw7.q4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(wi6.a0 ? 0.0f : bm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(68.0f) : 0), getMeasuredHeight() - 1, p0c.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            yi2 yi2Var = this.e;
            if (yi2Var != null && yi2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(yi2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        xxa xxaVar = this.b;
        if (xxaVar != null) {
            CharSequence text = xxaVar.getText();
            if (!TextUtils.isEmpty(text)) {
                sb.append(text);
            }
        }
        TextView textView = this.n;
        if (textView != null && textView.getVisibility() == 0) {
            CharSequence text2 = textView.getText();
            if (!TextUtils.isEmpty(text2)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(text2);
            }
        }
        xxa xxaVar2 = this.c;
        if (xxaVar2 != null) {
            CharSequence text3 = xxaVar2.getText();
            if (!TextUtils.isEmpty(text3)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(text3);
            }
        }
        if (sb.length() > 0) {
            accessibilityNodeInfo.setContentDescription(sb);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.a0 ? 56.0f : 58.0f) + (this.T ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAddButtonVisible(boolean z) {
        TextView textView = this.r;
        if (textView == null) {
            return;
        }
        textView.setVisibility(z ? 0 : 8);
    }

    public void setAvatarPadding(int i) {
        b(i, 0);
    }

    public void setCallCellStyle(int i) {
        this.a0 = true;
        xxa xxaVar = this.b;
        xxaVar.setTextSize(15);
        boolean z = wi6.a0;
        xxaVar.setLayoutParams(n6f.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        xxa xxaVar2 = this.c;
        xxaVar2.setTextSize(13);
        boolean z2 = wi6.a0;
        xxaVar2.setLayoutParams(n6f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = bm.M(22.0f);
        vc0 vc0Var = this.a;
        vc0Var.setRoundRadius(M);
        boolean z3 = wi6.a0;
        vc0Var.setLayoutParams(n6f.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        yi2 yi2Var = this.e;
        if (yi2Var != null) {
            boolean z4 = wi6.a0;
            yi2Var.setLayoutParams(n6f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
        }
    }

    public void setCheckDisabled(boolean z) {
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            checkBoxSquare.setDisabled(z);
        }
    }

    public void setCloseIcon(View.OnClickListener onClickListener) {
        ImageView imageView = this.y;
        if (onClickListener == null) {
            if (imageView != null) {
                removeView(imageView);
                this.y = null;
                return;
            }
            return;
        }
        if (imageView == null) {
            ImageView imageView2 = new ImageView(getContext());
            this.y = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER);
            bdf.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = p0c.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            k0c k0cVar = this.E;
            r1c.s(imageView3, i, k0cVar, mode);
            ImageView imageView4 = this.y;
            int i2 = p0c.c6;
            r1c.R(imageView4, p0c.d0(p0c.u0(i2, k0cVar), 5, -1), null, r1c.M(i2), k0cVar);
            ImageView imageView5 = this.y;
            boolean z = wi6.a0;
            addView(imageView5, n6f.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
        }
        this.y.setOnClickListener(onClickListener);
    }

    public void setCurrentId(int i) {
        this.K = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.b.setTypeface(typeface);
    }

    public void setQuery(String str) {
        this.M = str;
        i(0);
    }

    public void setSelfAsSavedMessages(boolean z) {
        this.L = z;
    }

    @Override // h0c
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            k0c k0cVar = this.E;
            if (!this.b0) {
                this.R = p0c.u0(p0c.s6, k0cVar);
                this.S = p0c.u0(p0c.Rl, k0cVar);
            }
            xxa xxaVar = this.c;
            if (xxaVar != null) {
                int textColor = xxaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    xxaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    xxaVar.setTextColor(this.R);
                }
            }
            vc0 vc0Var = this.a;
            if (vc0Var != null) {
                vc0Var.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public wnc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
