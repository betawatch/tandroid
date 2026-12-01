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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class yfc extends FrameLayout implements jr7, vsb {
    public final ysb E;
    public final bc0 F;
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
    public final b92 U;
    public long V;
    public boolean W;
    public final wb0 a;
    public boolean a0;
    public final dra b;
    public boolean b0;
    public final dra c;
    public final ImageView d;
    public final qh2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final tl w;
    public final tl x;
    public ImageView y;

    public yfc(int i, int i2, ysb ysbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.Q = bgc.t0;
        this.U = new b92(this);
        this.E = ysbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            of4.x(textView, ctb.Ji, ysbVar, 1, 14.0f);
            textView.setBackground(usb.f(ctb.Fi, 14.0f));
            textView.setText(ve6.M0(2131754479, null));
            textView.setPadding(gl.M(17.0f), 0, gl.M(17.0f), 0);
            boolean z3 = ve6.a0;
            addView(textView, uxe.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + gl.M(48.0f)) / gl.p);
        } else {
            i3 = 0;
        }
        this.R = ctb.v0(ctb.y6, ysbVar);
        this.S = ctb.v0(ctb.Zl, ysbVar);
        this.F = new bc0((ysb) null);
        wb0 wb0Var = new wb0((byte) 10, context, this);
        this.a = wb0Var;
        wb0Var.setRoundRadius(gl.M(24.0f));
        boolean z4 = ve6.a0;
        addView(wb0Var, uxe.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        dra draVar = new dra(context);
        this.b = draVar;
        aub.W(draVar, ctb.G6, ysbVar);
        draVar.setTypeface(gl.o());
        draVar.setTextSize(16);
        draVar.setGravity((ve6.a0 ? 5 : 3) | 48);
        boolean z5 = ve6.a0;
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
        addView(draVar, uxe.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new tl(gl.M(20.0f), draVar);
        this.x = new tl(gl.M(20.0f), draVar);
        dra draVar2 = new dra(context);
        this.c = draVar2;
        draVar2.setTextSize(15);
        draVar2.setGravity((ve6.a0 ? 5 : 3) | 48);
        boolean z6 = ve6.a0;
        addView(draVar2, uxe.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = ctb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        aub.s(imageView, i7, ysbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = ve6.a0;
        addView(imageView, uxe.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = ve6.a0;
            addView(checkBoxSquare, uxe.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            qh2 qh2Var = new qh2(21, ysbVar, context);
            this.e = qh2Var;
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(3);
            qh2Var.b(-1, ctb.d6, ctb.k7);
            boolean z9 = ve6.a0;
            addView(qh2Var, uxe.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            aub.s(imageView2, ctb.Fi, ysbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = ve6.a0;
            addView(imageView2, uxe.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            f4f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            aub.X(textView2, ctb.li, ysbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = ve6.a0;
            addView(textView2, uxe.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? ctb.ui : z ? ctb.ti : (z3 && TextUtils.isEmpty(str)) ? ctb.Fi : ctb.ce;
        ysb ysbVar = this.E;
        int v0 = ctb.v0(i, ysbVar);
        aub.X(textView, i, ysbVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(gl.M(6.0f), gl.M(0.66f), gl.M(6.0f), gl.M(1.0f));
            textView.setTranslationX(gl.M(6.0f));
            ShapeDrawable b0 = ctb.b0(gl.M(32.0f), ctb.p1(0.12f, v0));
            wtb K = aub.K(0.12f, i);
            textView.setBackground(b0);
            aub.j(textView, b0, K, null, ysbVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(ve6.M0(2131754375, null));
            textView.setPadding(gl.M(6.0f), gl.M(0.66f), gl.M(6.0f), gl.M(1.0f));
            textView.setTranslationX(gl.M(6.0f));
            rf0 Y = ctb.Y(ctb.p1(0.12f, v0), gl.M(32.0f), gl.M(32.0f));
            wtb K2 = aub.K(0.12f, i);
            textView.setBackground(Y);
            aub.j(textView, Y, null, K2, ysbVar);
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

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.Zl));
        hashSet.add(Integer.valueOf(ctb.d6));
        hashSet.add(Integer.valueOf(ctb.k7));
        hashSet.add(Integer.valueOf(ctb.ui));
        hashSet.add(Integer.valueOf(ctb.ti));
        hashSet.add(Integer.valueOf(ctb.ce));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        wb0 wb0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wb0Var.getLayoutParams();
        layoutParams.leftMargin = gl.M(ve6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = gl.M(ve6.a0 ? i + 7 : 0.0f);
        wb0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = ve6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = gl.M(i3);
        if (ve6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = gl.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = gl.M(ve6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = gl.M(ve6.a0 ? i + 64 + i2 : 28.0f);
        qh2 qh2Var = this.e;
        if (qh2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) qh2Var.getLayoutParams();
            layoutParams4.leftMargin = gl.M(ve6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = gl.M(ve6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        qh2 qh2Var = this.e;
        if (qh2Var != null) {
            if (qh2Var.getVisibility() != 0) {
                qh2Var.setVisibility(0);
            }
            qh2Var.a(z, z2);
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
        dra draVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            draVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && draVar != null) {
            try {
                charSequence = zw3.m(charSequence, draVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.l4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            js3.a(canvas, ctb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(cu7 cu7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = cu7Var.e;
        int i = this.Q;
        if (z2) {
            M0 = cu7Var.c <= 0 ? cu7Var.f ? ve6.M0(2131747759, null) : ve6.M0(2131747760, null) : ve6.M0(2131747764, null);
        } else {
            boolean z3 = cu7Var.b;
            int i2 = cu7Var.c;
            int i3 = cu7Var.a;
            int i4 = 2131747575;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747620;
                } else if (z3) {
                    M0 = ve6.M0(2131747637, null);
                }
                M0 = ve6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? ve6.M0(2131747637, null) : ve6.M0(2131747575, null) : currentTime < 3600 ? ve6.a0("WillUnmuteIn", null, 2131742415, ve6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? ve6.a0("WillUnmuteIn", null, 2131742415, ve6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? ve6.a0("WillUnmuteIn", null, 2131742415, ve6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = ve6.M0(2131747613, null);
            }
            if (cu7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (bh3.B(cu7Var.d)) {
            TLRPC.EncryptedChat a1 = fg7.s1(i).a1(Integer.valueOf((int) (cu7Var.d & 4294967295L)));
            if (a1 == null || (X1 = fg7.s1(i).X1(Long.valueOf(a1.user_id))) == null) {
                return;
            }
            d(X1, charSequence, M0, false);
            return;
        }
        if (bh3.D(cu7Var.d)) {
            Object X12 = fg7.s1(i).X1(Long.valueOf(cu7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object M02 = fg7.s1(i).M0(Long.valueOf(-cu7Var.d));
        if (M02 != null) {
            d(M02, charSequence, M0, z);
        }
    }

    public final void g(int i, fdc fdcVar, boolean z) {
        CharSequence M0;
        long j = fdcVar.y;
        if (j > 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
            String p = ogc.p(X1);
            if (X1 != null) {
                d(X1, null, !TextUtils.isEmpty(p) ? m00.i("@", p) : X1.bot ? ve6.M0(2131753141, null) : X1.contact ? ve6.M0(2131750749, null) : ve6.M0(2131750676, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat M02 = fg7.s1(i).M0(Long.valueOf(-j));
        if (M02 != null) {
            if (M02.participants_count != 0) {
                boolean V = ae2.V(M02);
                int i2 = M02.participants_count;
                M0 = V ? ve6.H(',', "Subscribers", i2) : ve6.H(',', "Members", i2);
            } else {
                M0 = !ae2.t0(M02) ? (!ae2.T(M02) || M02.megagroup) ? ve6.M0(2131748387, null) : ve6.M0(2131752291, null) : (!ae2.T(M02) || M02.megagroup) ? ve6.M0(2131748384, null) : ve6.M0(2131752280, null);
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
            i += gl.M(6.0f);
        }
        if (ve6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (ve6.a0) {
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
    public final void i(int i) {
        TLRPC.User user;
        TLRPC.Chat chat;
        TLRPC.FileLocation fileLocation;
        String str;
        ?? r10;
        ne0 ne0Var;
        bc0 bc0Var;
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
            this.W = ae2.Y(chat2);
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
            int i3 = fg7.s5;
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
                    str3 = gl.D2(gl.B2(ogc.r(user)));
                } else {
                    str3 = gl.D2(gl.B2(chat == null ? "" : chat.title));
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
        ne0 ne0Var2 = this.a;
        dra draVar = this.c;
        dra draVar2 = this.b;
        bc0 bc0Var2 = this.F;
        if (z6) {
            ((FrameLayout.LayoutParams) draVar2.getLayoutParams()).topMargin = gl.M(19.0f);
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
                    bc0Var2.f(11);
                    break;
                case 1:
                    bc0Var2.f(6);
                    break;
                case 2:
                    bc0Var2.f(5);
                    break;
                case 3:
                    bc0Var2.f(4);
                    break;
                case 4:
                    bc0Var2.f(24);
                    break;
                case 5:
                    bc0Var2.f(8);
                    break;
                case 6:
                    bc0Var2.f(10);
                    break;
                case 7:
                    bc0Var2.f(9);
                    break;
                case '\b':
                    bc0Var2.f(23);
                    break;
                case '\t':
                    bc0Var2.f(7);
                    break;
            }
            ne0Var2.p(null, "50_50", bc0Var2);
            this.J = "";
            bc0Var = bc0Var2;
            ne0Var = ne0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) draVar2.getLayoutParams()).topMargin = gl.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    bc0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.I;
                    int i4 = this.K;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        ne0Var = ne0Var2;
                        bc0Var = bc0Var2;
                        bc0Var.j(j, charSequence2, null, null);
                    } else {
                        ne0Var = ne0Var2;
                        long j2 = i4;
                        bc0Var = bc0Var2;
                        bc0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.L && ogc.D(user)) {
                    draVar2.l(ve6.M0(2131745621, null), true);
                    draVar.l(null, false);
                    bc0Var2.f(1);
                    ne0Var2.n(null, "50_50", bc0Var2, user);
                    ((FrameLayout.LayoutParams) draVar2.getLayoutParams()).topMargin = gl.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                bc0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.O = userStatus3.expires;
                } else {
                    this.O = 0;
                }
            }
            bc0Var = bc0Var2;
            ne0Var = ne0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.I;
        ysb ysbVar = this.E;
        if (charSequence3 != null) {
            this.N = r10;
            String str6 = this.M;
            if (str6 != null) {
                charSequence3 = gl.v1(charSequence3, str6, ysbVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = zw3.m(charSequence3, draVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                draVar2.l(charSequence3, z3);
            }
            z3 = false;
            draVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? ogc.r(user) : gl.D2(gl.B2(str));
                this.N = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String D2 = gl.D2(gl.B2(str));
                this.N = D2;
                str2 = D2;
            } else {
                this.N = "";
                str2 = str4;
            }
            String str7 = this.M;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = gl.v1(str2, str7, ysbVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = zw3.m(charSequence4, draVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                draVar2.l(charSequence4, z2);
            }
            z2 = false;
            draVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? bh3.c(user) : chat != null ? bh3.c(chat) : 0L;
        tl tlVar = this.w;
        if (c3 == 0) {
            tlVar.g(r10, false);
            draVar2.setLeftDrawable((Drawable) r10);
        } else {
            tlVar.j(c3, false);
            tlVar.k(Integer.valueOf(ctb.v0(ctb.z9, ysbVar)));
            draVar2.setLeftDrawable(tlVar);
        }
        int i5 = this.Q;
        if (user != null) {
            fg7.s1(i5);
            if (fg7.F2(user) && !fg7.s1(i5).M3()) {
                if (bh3.f(user.emoji_status) != 0) {
                    long f = bh3.f(user.emoji_status);
                    tl tlVar2 = this.x;
                    tlVar2.j(f, false);
                    tlVar2.k(Integer.valueOf(ctb.v0(ctb.z9, ysbVar)));
                    draVar2.i(tlVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        wfc wfcVar = new wfc(gl.M(14.0f), gl.M(14.0f), this.s);
                        this.s = wfcVar;
                        aub.x(this, wfcVar, ctb.z9, ysbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    draVar2.i(this.s);
                }
                draVar2.setRightDrawableTopPadding(-gl.M(0.5f));
                if (this.J == null) {
                    draVar.setTextColor(this.R);
                    CharSequence charSequence5 = this.J;
                    String str8 = this.M;
                    if (str8 != null) {
                        charSequence5 = gl.v1(charSequence5, str8, ysbVar);
                    }
                    i2 = 0;
                    draVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    draVar.setTextColor(this.R);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        draVar.l(ve6.M0(2131752919, r10), false);
                    } else {
                        i2 = 0;
                        draVar.l(ve6.M0(2131752920, r10), false);
                    }
                } else if (user.id == bgc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || fg7.s1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    draVar.setTextColor(this.S);
                    draVar.l(ve6.M0(2131747545, r10), false);
                } else {
                    draVar.setTextColor(this.R);
                    i2 = 0;
                    draVar.l(ve6.d0(i5, user, r10, r10), false);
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
                    ne0Var.g(user, bc0Var);
                } else if (chat != null) {
                    ne0Var.g(chat, bc0Var);
                } else {
                    ne0Var.setImageDrawable(bc0Var);
                }
                ne0Var.setRoundRadius(!this.W ? gl.M(12.777778f) : (chat == null || !chat.forum) ? gl.M(24.0f) : gl.M(14.0f));
                aub.W(draVar2, ctb.G6, ysbVar);
            }
        }
        draVar2.i(r10);
        draVar2.setRightDrawableTopPadding(0);
        if (this.J == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.P = fileLocation;
        if (user == null) {
        }
        ne0Var.setRoundRadius(!this.W ? gl.M(12.777778f) : (chat == null || !chat.forum) ? gl.M(24.0f) : gl.M(14.0f));
        aub.W(draVar2, ctb.G6, ysbVar);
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
        nr7.e().b(this, nr7.l4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.e().n(this, nr7.l4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(ve6.a0 ? 0.0f : gl.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(68.0f) : 0), getMeasuredHeight() - 1, ctb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            qh2 qh2Var = this.e;
            if (qh2Var != null && qh2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(qh2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        dra draVar = this.b;
        if (draVar != null) {
            CharSequence text = draVar.getText();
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
        dra draVar2 = this.c;
        if (draVar2 != null) {
            CharSequence text3 = draVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.a0 ? 56.0f : 58.0f) + (this.T ? 1 : 0), TLObject.FLAG_30));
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
        dra draVar = this.b;
        draVar.setTextSize(15);
        boolean z = ve6.a0;
        draVar.setLayoutParams(uxe.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        dra draVar2 = this.c;
        draVar2.setTextSize(13);
        boolean z2 = ve6.a0;
        draVar2.setLayoutParams(uxe.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = gl.M(22.0f);
        wb0 wb0Var = this.a;
        wb0Var.setRoundRadius(M);
        boolean z3 = ve6.a0;
        wb0Var.setLayoutParams(uxe.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        qh2 qh2Var = this.e;
        if (qh2Var != null) {
            boolean z4 = ve6.a0;
            qh2Var.setLayoutParams(uxe.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            f4f.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = ctb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ysb ysbVar = this.E;
            aub.s(imageView3, i, ysbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = ctb.i6;
            aub.R(imageView4, ctb.f0(ctb.v0(i2, ysbVar), 5, -1), null, aub.M(i2), ysbVar);
            ImageView imageView5 = this.y;
            boolean z = ve6.a0;
            addView(imageView5, uxe.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // vsb
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            ysb ysbVar = this.E;
            if (!this.b0) {
                this.R = ctb.v0(ctb.y6, ysbVar);
                this.S = ctb.v0(ctb.Zl, ysbVar);
            }
            dra draVar = this.c;
            if (draVar != null) {
                int textColor = draVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    draVar.setTextColor(this.S);
                } else if (textColor == i) {
                    draVar.setTextColor(this.R);
                }
            }
            wb0 wb0Var = this.a;
            if (wb0Var != null) {
                wb0Var.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public yfc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
