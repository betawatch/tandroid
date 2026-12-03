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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class vgc extends FrameLayout implements as7, ptb {
    public final stb E;
    public final pc0 F;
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
    public final p92 U;
    public long V;
    public boolean W;
    public final kc0 a;
    public boolean a0;
    public final ura b;
    public boolean b0;
    public final ura c;
    public final ImageView d;
    public final ei2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final cm w;
    public final cm x;
    public ImageView y;

    public vgc(int i, int i2, stb stbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.Q = ygc.t0;
        this.U = new p92(this);
        this.E = stbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            zt2.t(textView, wtb.Ji, stbVar, 1, 14.0f);
            textView.setBackground(otb.f(wtb.Fi, 14.0f));
            textView.setText(qf6.M0(2131754479, null));
            textView.setPadding(pl.M(17.0f), 0, pl.M(17.0f), 0);
            boolean z3 = qf6.a0;
            addView(textView, sye.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + pl.M(48.0f)) / pl.p);
        } else {
            i3 = 0;
        }
        this.R = wtb.v0(wtb.y6, stbVar);
        this.S = wtb.v0(wtb.Zl, stbVar);
        this.F = new pc0((stb) null);
        kc0 kc0Var = new kc0((byte) 10, context, this);
        this.a = kc0Var;
        kc0Var.setRoundRadius(pl.M(24.0f));
        boolean z4 = qf6.a0;
        addView(kc0Var, sye.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        ura uraVar = new ura(context);
        this.b = uraVar;
        uub.W(uraVar, wtb.G6, stbVar);
        uraVar.setTypeface(pl.o());
        uraVar.setTextSize(16);
        uraVar.setGravity((qf6.a0 ? 5 : 3) | 48);
        boolean z5 = qf6.a0;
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
        addView(uraVar, sye.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new cm(pl.M(20.0f), uraVar);
        this.x = new cm(pl.M(20.0f), uraVar);
        ura uraVar2 = new ura(context);
        this.c = uraVar2;
        uraVar2.setTextSize(15);
        uraVar2.setGravity((qf6.a0 ? 5 : 3) | 48);
        boolean z6 = qf6.a0;
        addView(uraVar2, sye.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = wtb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView, i7, stbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = qf6.a0;
        addView(imageView, sye.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = qf6.a0;
            addView(checkBoxSquare, sye.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            ei2 ei2Var = new ei2(21, stbVar, context);
            this.e = ei2Var;
            ei2Var.setDrawUnchecked(false);
            ei2Var.setDrawBackgroundAsArc(3);
            ei2Var.b(-1, wtb.d6, wtb.k7);
            boolean z9 = qf6.a0;
            addView(ei2Var, sye.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            uub.s(imageView2, wtb.Fi, stbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = qf6.a0;
            addView(imageView2, sye.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            d5f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            uub.X(textView2, wtb.li, stbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = qf6.a0;
            addView(textView2, sye.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? wtb.ui : z ? wtb.ti : (z3 && TextUtils.isEmpty(str)) ? wtb.Fi : wtb.ce;
        stb stbVar = this.E;
        int v0 = wtb.v0(i, stbVar);
        uub.X(textView, i, stbVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(pl.M(6.0f), pl.M(0.66f), pl.M(6.0f), pl.M(1.0f));
            textView.setTranslationX(pl.M(6.0f));
            ShapeDrawable b0 = wtb.b0(pl.M(32.0f), wtb.p1(0.12f, v0));
            qub K = uub.K(0.12f, i);
            textView.setBackground(b0);
            uub.j(textView, b0, K, null, stbVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(qf6.M0(2131754375, null));
            textView.setPadding(pl.M(6.0f), pl.M(0.66f), pl.M(6.0f), pl.M(1.0f));
            textView.setTranslationX(pl.M(6.0f));
            fg0 Y = wtb.Y(wtb.p1(0.12f, v0), pl.M(32.0f), pl.M(32.0f));
            qub K2 = uub.K(0.12f, i);
            textView.setBackground(Y);
            uub.j(textView, Y, null, K2, stbVar);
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

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.Zl));
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.k7));
        hashSet.add(Integer.valueOf(wtb.ui));
        hashSet.add(Integer.valueOf(wtb.ti));
        hashSet.add(Integer.valueOf(wtb.ce));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        kc0 kc0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kc0Var.getLayoutParams();
        layoutParams.leftMargin = pl.M(qf6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = pl.M(qf6.a0 ? i + 7 : 0.0f);
        kc0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = qf6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = pl.M(i3);
        if (qf6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = pl.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = pl.M(qf6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = pl.M(qf6.a0 ? i + 64 + i2 : 28.0f);
        ei2 ei2Var = this.e;
        if (ei2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ei2Var.getLayoutParams();
            layoutParams4.leftMargin = pl.M(qf6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = pl.M(qf6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        ei2 ei2Var = this.e;
        if (ei2Var != null) {
            if (ei2Var.getVisibility() != 0) {
                ei2Var.setVisibility(0);
            }
            ei2Var.a(z, z2);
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
        ura uraVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            uraVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && uraVar != null) {
            try {
                charSequence = tx3.m(charSequence, uraVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            dt3.a(canvas, wtb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(tu7 tu7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = tu7Var.e;
        int i = this.Q;
        if (z2) {
            M0 = tu7Var.c <= 0 ? tu7Var.f ? qf6.M0(2131747754, null) : qf6.M0(2131747755, null) : qf6.M0(2131747759, null);
        } else {
            boolean z3 = tu7Var.b;
            int i2 = tu7Var.c;
            int i3 = tu7Var.a;
            int i4 = 2131747570;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747615;
                } else if (z3) {
                    M0 = qf6.M0(2131747632, null);
                }
                M0 = qf6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? qf6.M0(2131747632, null) : qf6.M0(2131747570, null) : currentTime < 3600 ? qf6.a0("WillUnmuteIn", null, 2131742407, qf6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? qf6.a0("WillUnmuteIn", null, 2131742407, qf6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? qf6.a0("WillUnmuteIn", null, 2131742407, qf6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = qf6.M0(2131747608, null);
            }
            if (tu7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (vh3.B(tu7Var.d)) {
            TLRPC.EncryptedChat a1 = ah7.s1(i).a1(Integer.valueOf((int) (tu7Var.d & 4294967295L)));
            if (a1 == null || (X1 = ah7.s1(i).X1(Long.valueOf(a1.user_id))) == null) {
                return;
            }
            d(X1, charSequence, M0, false);
            return;
        }
        if (vh3.D(tu7Var.d)) {
            Object X12 = ah7.s1(i).X1(Long.valueOf(tu7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object M02 = ah7.s1(i).M0(Long.valueOf(-tu7Var.d));
        if (M02 != null) {
            d(M02, charSequence, M0, z);
        }
    }

    public final void g(int i, cec cecVar, boolean z) {
        CharSequence M0;
        long j = cecVar.y;
        if (j > 0) {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(j));
            String p = mhc.p(X1);
            if (X1 != null) {
                d(X1, null, !TextUtils.isEmpty(p) ? a10.i("@", p) : X1.bot ? qf6.M0(2131753141, null) : X1.contact ? qf6.M0(2131750749, null) : qf6.M0(2131750676, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat M02 = ah7.s1(i).M0(Long.valueOf(-j));
        if (M02 != null) {
            if (M02.participants_count != 0) {
                boolean V = oe2.V(M02);
                int i2 = M02.participants_count;
                M0 = V ? qf6.H(',', "Subscribers", i2) : qf6.H(',', "Members", i2);
            } else {
                M0 = !oe2.t0(M02) ? (!oe2.T(M02) || M02.megagroup) ? qf6.M0(2131748384, null) : qf6.M0(2131752291, null) : (!oe2.T(M02) || M02.megagroup) ? qf6.M0(2131748381, null) : qf6.M0(2131752280, null);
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
            i += pl.M(6.0f);
        }
        if (qf6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (qf6.a0) {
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
        bf0 bf0Var;
        pc0 pc0Var;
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
            this.W = oe2.Y(chat2);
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
            int i3 = ah7.u5;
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
                    str3 = pl.E2(pl.C2(mhc.r(user)));
                } else {
                    str3 = pl.E2(pl.C2(chat == null ? "" : chat.title));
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
        bf0 bf0Var2 = this.a;
        ura uraVar = this.c;
        ura uraVar2 = this.b;
        pc0 pc0Var2 = this.F;
        if (z6) {
            ((FrameLayout.LayoutParams) uraVar2.getLayoutParams()).topMargin = pl.M(19.0f);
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
                    pc0Var2.f(11);
                    break;
                case 1:
                    pc0Var2.f(6);
                    break;
                case 2:
                    pc0Var2.f(5);
                    break;
                case 3:
                    pc0Var2.f(4);
                    break;
                case 4:
                    pc0Var2.f(24);
                    break;
                case 5:
                    pc0Var2.f(8);
                    break;
                case 6:
                    pc0Var2.f(10);
                    break;
                case 7:
                    pc0Var2.f(9);
                    break;
                case '\b':
                    pc0Var2.f(23);
                    break;
                case '\t':
                    pc0Var2.f(7);
                    break;
            }
            bf0Var2.p(null, "50_50", pc0Var2);
            this.J = "";
            pc0Var = pc0Var2;
            bf0Var = bf0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) uraVar2.getLayoutParams()).topMargin = pl.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    pc0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.I;
                    int i4 = this.K;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        bf0Var = bf0Var2;
                        pc0Var = pc0Var2;
                        pc0Var.j(j, charSequence2, null, null);
                    } else {
                        bf0Var = bf0Var2;
                        long j2 = i4;
                        pc0Var = pc0Var2;
                        pc0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.L && mhc.D(user)) {
                    uraVar2.l(qf6.M0(2131745614, null), true);
                    uraVar.l(null, false);
                    pc0Var2.f(1);
                    bf0Var2.n(null, "50_50", pc0Var2, user);
                    ((FrameLayout.LayoutParams) uraVar2.getLayoutParams()).topMargin = pl.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                pc0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.O = userStatus3.expires;
                } else {
                    this.O = 0;
                }
            }
            pc0Var = pc0Var2;
            bf0Var = bf0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.I;
        stb stbVar = this.E;
        if (charSequence3 != null) {
            this.N = r10;
            String str6 = this.M;
            if (str6 != null) {
                charSequence3 = pl.w1(charSequence3, str6, stbVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = tx3.m(charSequence3, uraVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                uraVar2.l(charSequence3, z3);
            }
            z3 = false;
            uraVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? mhc.r(user) : pl.E2(pl.C2(str));
                this.N = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String E2 = pl.E2(pl.C2(str));
                this.N = E2;
                str2 = E2;
            } else {
                this.N = "";
                str2 = str4;
            }
            String str7 = this.M;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = pl.w1(str2, str7, stbVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = tx3.m(charSequence4, uraVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                uraVar2.l(charSequence4, z2);
            }
            z2 = false;
            uraVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? vh3.c(user) : chat != null ? vh3.c(chat) : 0L;
        cm cmVar = this.w;
        if (c3 == 0) {
            cmVar.g(r10, false);
            uraVar2.setLeftDrawable((Drawable) r10);
        } else {
            cmVar.j(c3, false);
            cmVar.k(Integer.valueOf(wtb.v0(wtb.z9, stbVar)));
            uraVar2.setLeftDrawable(cmVar);
        }
        int i5 = this.Q;
        if (user != null) {
            ah7.s1(i5);
            if (ah7.F2(user) && !ah7.s1(i5).N3()) {
                if (vh3.f(user.emoji_status) != 0) {
                    long f = vh3.f(user.emoji_status);
                    cm cmVar2 = this.x;
                    cmVar2.j(f, false);
                    cmVar2.k(Integer.valueOf(wtb.v0(wtb.z9, stbVar)));
                    uraVar2.i(cmVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        tgc tgcVar = new tgc(pl.M(14.0f), pl.M(14.0f), this.s);
                        this.s = tgcVar;
                        uub.x(this, tgcVar, wtb.z9, stbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    uraVar2.i(this.s);
                }
                uraVar2.setRightDrawableTopPadding(-pl.M(0.5f));
                if (this.J == null) {
                    uraVar.setTextColor(this.R);
                    CharSequence charSequence5 = this.J;
                    String str8 = this.M;
                    if (str8 != null) {
                        charSequence5 = pl.w1(charSequence5, str8, stbVar);
                    }
                    i2 = 0;
                    uraVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    uraVar.setTextColor(this.R);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        uraVar.l(qf6.M0(2131752919, r10), false);
                    } else {
                        i2 = 0;
                        uraVar.l(qf6.M0(2131752920, r10), false);
                    }
                } else if (user.id == ygc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || ah7.s1(i5).c0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    uraVar.setTextColor(this.S);
                    uraVar.l(qf6.M0(2131747540, r10), false);
                } else {
                    uraVar.setTextColor(this.R);
                    i2 = 0;
                    uraVar.l(qf6.d0(i5, user, r10, r10), false);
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
                    bf0Var.g(user, pc0Var);
                } else if (chat != null) {
                    bf0Var.g(chat, pc0Var);
                } else {
                    bf0Var.setImageDrawable(pc0Var);
                }
                bf0Var.setRoundRadius(!this.W ? pl.M(12.777778f) : (chat == null || !chat.forum) ? pl.M(24.0f) : pl.M(14.0f));
                uub.W(uraVar2, wtb.G6, stbVar);
            }
        }
        uraVar2.i(r10);
        uraVar2.setRightDrawableTopPadding(0);
        if (this.J == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.P = fileLocation;
        if (user == null) {
        }
        bf0Var.setRoundRadius(!this.W ? pl.M(12.777778f) : (chat == null || !chat.forum) ? pl.M(24.0f) : pl.M(14.0f));
        uub.W(uraVar2, wtb.G6, stbVar);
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
        es7.e().b(this, es7.l4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.l4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(qf6.a0 ? 0.0f : pl.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(68.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            ei2 ei2Var = this.e;
            if (ei2Var != null && ei2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(ei2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        ura uraVar = this.b;
        if (uraVar != null) {
            CharSequence text = uraVar.getText();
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
        ura uraVar2 = this.c;
        if (uraVar2 != null) {
            CharSequence text3 = uraVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(this.a0 ? 56.0f : 58.0f) + (this.T ? 1 : 0), TLObject.FLAG_30));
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
        ura uraVar = this.b;
        uraVar.setTextSize(15);
        boolean z = qf6.a0;
        uraVar.setLayoutParams(sye.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        ura uraVar2 = this.c;
        uraVar2.setTextSize(13);
        boolean z2 = qf6.a0;
        uraVar2.setLayoutParams(sye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = pl.M(22.0f);
        kc0 kc0Var = this.a;
        kc0Var.setRoundRadius(M);
        boolean z3 = qf6.a0;
        kc0Var.setLayoutParams(sye.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        ei2 ei2Var = this.e;
        if (ei2Var != null) {
            boolean z4 = qf6.a0;
            ei2Var.setLayoutParams(sye.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            d5f.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = wtb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            stb stbVar = this.E;
            uub.s(imageView3, i, stbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = wtb.i6;
            uub.R(imageView4, wtb.f0(wtb.v0(i2, stbVar), 5, -1), null, uub.M(i2), stbVar);
            ImageView imageView5 = this.y;
            boolean z = qf6.a0;
            addView(imageView5, sye.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // ptb
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            stb stbVar = this.E;
            if (!this.b0) {
                this.R = wtb.v0(wtb.y6, stbVar);
                this.S = wtb.v0(wtb.Zl, stbVar);
            }
            ura uraVar = this.c;
            if (uraVar != null) {
                int textColor = uraVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    uraVar.setTextColor(this.S);
                } else if (textColor == i) {
                    uraVar.setTextColor(this.R);
                }
            }
            kc0 kc0Var = this.a;
            if (kc0Var != null) {
                kc0Var.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public vgc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
