// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wx1 implements h8c, cj7 {
    public final /* synthetic */ yx1 B;
    public SparseIntArray e;
    public h64 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public boolean m;
    public boolean n;
    public fh7 o;
    public fh7 p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public Bitmap v;
    public int w;
    public boolean x;
    public boolean y;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final mra c = new mra();
    public SparseIntArray d = new SparseIntArray();
    public final Rect z = new Rect();
    public final Rect A = new Rect();
    public boolean j = l8c.I.o();

    public wx1(yx1 yx1Var) {
        int i;
        int i2;
        s9c s9cVar;
        this.B = yx1Var;
        if (q(false)) {
            i = ((e) yx1Var).currentAccount;
            oj2 e = oj2.e(i);
            long j = yx1Var.p6;
            LongSparseArray longSparseArray = e.h;
            s9c s9cVar2 = (s9c) longSparseArray.get(j);
            if (s9cVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        s9cVar = new s9c(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        s9cVar = new s9c(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        s9cVar = new s9c(string, null);
                    }
                    s9cVar2 = s9cVar;
                    longSparseArray.put(j, s9cVar2);
                }
                s9cVar2 = null;
                longSparseArray.put(j, s9cVar2);
            }
            this.f = e.g(s9cVar2);
            i2 = ((e) yx1Var).currentAccount;
            TLRPC.WallPaper c = oj2.e(i2).c(yx1Var.p6);
            this.g = c;
            h64 h64Var = this.f;
            if (h64Var != null || c != null) {
                t(h64Var, c, false);
                cn.g3(new wd((byte) 18));
            }
        }
        u();
        if (ThemeEditorView.p == null) {
            l8c.s1(true, true);
            return;
        }
        cn.g3(new wd((byte) 18));
    }

    @Override // h8c
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? l8c.I.o() : this.j;
    }

    @Override // h8c
    public final ColorFilter b() {
        return l8c.p3;
    }

    @Override // h8c
    public final Paint c(String str) {
        h64 h64Var = this.f;
        HashMap hashMap = this.b;
        if (h64Var != null || this.h != null || this.l) {
            int N0 = l8c.N0(str);
            return N0 != 0 ? this.c.c(N0) : (Paint) hashMap.get(str);
        }
        if (this.n && l8c.N0(str) == 0) {
            return (Paint) hashMap.get(str);
        }
        return null;
    }

    @Override // h8c
    public final mra d() {
        return (this.f == null && this.h == null && !this.l) ? l8c.X : this.c;
    }

    @Override // h8c
    public final boolean e() {
        return yxa.B0;
    }

    @Override // h8c
    public final int f(int i) {
        return h(i);
    }

    @Override // h8c
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : l8c.X.e();
    }

    @Override // h8c
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // h8c
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = l8c.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return l8c.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = l8c.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? l8c.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // h8c
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // h8c
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return l8c.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? l8c.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final int l(int i, int i2) {
        if (this.x) {
            return -1;
        }
        if (!yxa.B0) {
            i = i2;
        }
        return k(i, true);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : l8c.r0();
    }

    public final void n() {
        Drawable fh7Var;
        this.m = yxa.B0;
        for (Map.Entry entry : l8c.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    fh7Var = new fh7(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    fh7Var = new fh7(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    fh7Var = new fh7(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    fh7Var = new fh7(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    fh7Var = new fh7(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    fh7Var = new fh7(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    fh7Var = new fh7(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    fh7Var = new fh7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    fh7Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (fh7Var != null) {
                        int intValue = ((Integer) l8c.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            l8c.B1(l8c.u0(intValue, this), fh7Var);
                            break;
                        }
                    }
                    break;
            }
            if (fh7Var != null) {
                this.a.put((String) entry.getKey(), fh7Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : l8c.Xl.entrySet()) {
            Paint paint2 = (Paint) entry.getValue();
            if (paint2 instanceof TextPaint) {
                paint = new TextPaint();
                paint.setTextSize(paint2.getTextSize());
                paint.setTypeface(paint2.getTypeface());
            } else {
                paint = new Paint();
            }
            if ((paint2.getFlags() & 1) != 0) {
                paint.setFlags(1);
            }
            int intValue = ((Integer) l8c.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(l8c.u0(intValue, this));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(Drawable drawable) {
        float f;
        float f2;
        eg9 eg9Var;
        Bitmap bitmap;
        int i;
        int i2;
        Drawable drawable2 = drawable;
        if (this.B.Ka != null) {
            return;
        }
        int i3 = cn.q(drawable2)[0];
        int k = k(l8c.Wc, false);
        int i4 = l8c.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean z = yxa.B0;
        if (z) {
            i3 = or2.l(k(l8c.ya, false), k(l8c.oa, false));
        }
        this.w = i3;
        if (drawable2 instanceof fc2) {
            fc2 fc2Var = (fc2) drawable2;
            f = fc2Var.f == null ? fc2Var.d : 0.0f;
            drawable2 = fc2Var.c(false);
        } else {
            f = 0.0f;
        }
        this.x = !z && ((drawable2 instanceof dv7) || (drawable2 instanceof BitmapDrawable));
        h64 h64Var = this.f;
        boolean z2 = (h64Var == null || h64Var.h() == null || !this.j) ? false : true;
        boolean z3 = this.x;
        this.y = z3;
        if (!z3) {
            f2 = 0.0f;
            eg9Var = null;
            bitmap = null;
        } else if (drawable2 instanceof BitmapDrawable) {
            Bitmap bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
            int i5 = 40;
            if (bitmap2.getWidth() > bitmap2.getHeight()) {
                i2 = (int) ((40.0f / bitmap2.getWidth()) * bitmap2.getHeight());
            } else {
                i5 = (int) ((40.0f / bitmap2.getHeight()) * bitmap2.getWidth());
                i2 = 40;
            }
            bitmap = Bitmap.createBitmap(i5, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            f2 = 0.0f;
            int width = bitmap2.getWidth();
            int height = bitmap2.getHeight();
            Rect rect = this.z;
            rect.set(0, 0, width, height);
            Rect rect2 = this.A;
            rect2.set(0, 0, i5, i2);
            canvas.drawBitmap(bitmap2, rect, rect2, (Paint) null);
            Utilities.blurBitmap(bitmap, 3);
            canvas.drawColor(or2.p(-16777216, (int) (f * 255.0f)));
            eg9Var = null;
        } else {
            f2 = 0.0f;
            dv7 dv7Var = (dv7) drawable2;
            bitmap = dv7Var.h;
            int i6 = i6b.W;
            eg9Var = new eg9(dv7Var, (byte) 15);
            if (z2) {
                bitmap = Bitmap.createBitmap(bitmap);
                new Canvas(bitmap).drawColor(-870178270);
            }
        }
        mra mraVar = this.c;
        mraVar.h(bitmap, eg9Var);
        mraVar.i(1).c.a(i3);
        mraVar.i(2).c.a(i3);
        if (this.x) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (drawable2 instanceof dv7) {
                if (((dv7) drawable2).s >= f2) {
                    colorMatrix.setSaturation(1.6f);
                    cn.p2(colorMatrix, this.j ? 0.97f : 0.92f);
                    cn.h(colorMatrix, this.j ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    cn.p2(colorMatrix, this.j ? 0.4f : 0.8f);
                    cn.h(colorMatrix, this.j ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cn.p2(colorMatrix, this.j ? 0.9f : 0.84f);
                cn.h(colorMatrix, this.j ? 0.04f : 0.06f);
            }
            mraVar.f(1, colorMatrix, j38.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            cn.i(colorMatrix2, 0.26f);
            cn.p2(colorMatrix2, 0.92f);
            mraVar.f(2, colorMatrix2, j38.d4);
        } else {
            mraVar.f(1, null, j38.d4);
            mraVar.f(2, null, j38.d4);
        }
        if (this.y) {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            cn.i(colorMatrix3, 2.5f);
            cn.p2(colorMatrix3, 0.75f);
            i = 3;
            mraVar.f(3, colorMatrix3, 64);
        } else {
            i = 3;
            mraVar.f(3, null, j38.d4);
        }
        if (k2 == 0) {
            k2 = h(i4);
        }
        mraVar.i(i).c.a(k2);
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        yx1 yx1Var = this.B;
        if (yx1Var.h != null) {
            return false;
        }
        if (z) {
            return (yx1Var.e != null || (user = yx1Var.f) == null || user.bot) ? false : true;
        }
        return true;
    }

    public final void r() {
        for (Map.Entry entry : this.a.entrySet()) {
            int intValue = ((Integer) l8c.Wl.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !(entry.getValue() instanceof fh7)) {
                String str = (String) entry.getKey();
                str.getClass();
                switch (str) {
                    case "drawableBotLink":
                    case "drawableBotLock":
                    case "drawableMsgStickerCheck":
                    case "drawableMsgStickerClock":
                    case "drawableMsgStickerViews":
                    case "drawableMsgStickerReplies":
                    case "drawableShareIcon":
                    case "drawable_botInvite":
                    case "drawableCommentSticker":
                    case "drawableReplyIcon":
                    case "drawableMsgStickerHalfCheck":
                    case "drawableMsgStickerPinned":
                    case "drawableGoIcon":
                    case "drawableBotInline":
                        break;
                    default:
                        l8c.B1(l8c.u0(intValue, this), (Drawable) entry.getValue());
                        break;
                }
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue2 = ((Integer) l8c.Yl.get((String) entry2.getKey())).intValue();
            if (intValue2 >= 0) {
                String str2 = (String) entry2.getKey();
                if (!"paintChatActionText".equals(str2) && !"paintChatBotButton".equals(str2)) {
                    ((Paint) entry2.getValue()).setColor(l8c.u0(intValue2, this));
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r8 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        if (android.text.TextUtils.equals(oj2.h(r15), oj2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(h64 h64Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        hx5 hx5Var;
        hx5 hx5Var2;
        boolean equals;
        yx1 yx1Var = this.B;
        hx5Var = ((e) yx1Var).parentLayout;
        if (hx5Var == null || yx1Var.Ka != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        s9c s9cVar = h64Var != null ? h64Var.c : null;
        h64 h64Var2 = this.f;
        s9c s9cVar2 = h64Var2 != null ? h64Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (s9c.a(s9cVar2, s9cVar) && this.j == booleanValue) {
                pv3 pv3Var = oj2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(fc2.e(wallPaper.settings), fc2.e(wallPaper2.settings))) {
                            }
                        }
                    }
                    equals = false;
                }
                if (equals) {
                    return;
                }
            }
        }
        this.j = booleanValue;
        k8c B0 = booleanValue ? l8c.J : l8c.B0();
        gx5 gx5Var = new gx5(B0, B0.c0, B0.o(), !z);
        h64 h64Var3 = this.f;
        if (h64Var3 == null && this.g == null) {
            Drawable r0 = l8c.r0();
            this.x = r0 instanceof dv7;
            p(r0);
        } else {
            if (this.x) {
                Drawable drawable = this.h;
                if (drawable instanceof dv7) {
                    this.v = ((dv7) drawable).h;
                    if (h64Var3 != null && h64Var3.h() != null && this.j) {
                        this.v = Bitmap.createBitmap(this.v);
                        new Canvas(this.v).drawColor(-870178270);
                    }
                }
            }
            Drawable drawable2 = this.h;
            if (drawable2 != null) {
                p(drawable2);
            }
        }
        this.u = this.w;
        int i = l8c.za;
        this.q = l(i, l8c.Tc);
        int i2 = l8c.Uc;
        this.r = l(i, i2);
        this.s = l(l8c.Ba, i2);
        this.t = l(l8c.Aa, l8c.Vc);
        if (h64Var != null || wallPaper != null) {
            int i3 = cn.q(this.h)[0];
            this.n = false;
            n();
            o();
        }
        gx5Var.f = false;
        if (yx1Var.p6 < 0) {
            gx5Var.g = false;
        }
        gx5Var.h = new gi((Object) this, (Object) h64Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            gx5Var.k = new tx1(this);
            gx5Var.i = new qx1(this, b2);
            gx5Var.j = new qx1(this, b);
        } else {
            if (yx1Var.q1 != null) {
                yx1Var.Xc();
            }
            gx5Var.h.run();
        }
        gx5Var.e = true;
        gx5Var.m = this;
        gx5Var.l = (short) 250;
        hx5Var2 = ((e) yx1Var).parentLayout;
        ((ActionBarLayout) hx5Var2).e(gx5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(h64 h64Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        int i3;
        int i4;
        j8c j8cVar;
        SparseIntArray T0;
        int indexOfKey2;
        k8c k8cVar;
        boolean z2;
        Drawable drawable;
        int i5;
        char c;
        k8c Q0;
        int i6;
        k8c Q02;
        h64 h64Var2 = h64Var;
        yx1 yx1Var = this.B;
        if (yx1Var.Ka != null) {
            return;
        }
        this.f = h64Var2;
        this.g = wallPaper;
        Drawable backgroundImage = yx1Var.fragmentView != null ? yx1Var.q1.getBackgroundImage() : null;
        dv7 dv7Var = backgroundImage instanceof dv7 ? (dv7) backgroundImage : null;
        int i7 = dv7Var != null ? dv7Var.g : 0;
        if ((h64Var2 == null || h64Var2.a) && wallPaper == null && (indexOfKey = l8c.dm.indexOfKey(l8c.Wc)) >= 0) {
            l8c.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (h64Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = l8c.r0();
            if (r0 instanceof dv7) {
                ((dv7) r0).x(i7);
            }
            this.h = null;
            if (l8c.I.o() == this.j) {
                Q02 = l8c.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (l8c.Q0(string) != null && !l8c.Q0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (l8c.Q0(string2) != null && l8c.Q0(string2).o()) {
                    str = string2;
                }
                Q02 = this.j ? l8c.Q0(str) : l8c.Q0(str2);
            }
            l8c.q(Q02, false, this.j);
            p(this.h);
            this.l = false;
            u();
            return;
        }
        this.l = false;
        if (a.b != null) {
            l8c.H(a.b, false);
        }
        if (h64Var2 == null) {
            this.d = new SparseIntArray();
            i4 = 0;
            i2 = 2;
            i3 = -16777216;
        } else {
            i = ((e) this.B).currentAccount;
            boolean z3 = this.j;
            i2 = 2;
            ArrayList arrayList = h64Var2.f;
            i3 = -16777216;
            k8c j = h64Var2.j(z3 ? 1 : 0);
            if (j == null) {
                int i8 = ((g64) h64Var2.f.get(z3 ? 1 : 0)).d;
                i4 = 0;
                g64 g64Var = (g64) ((sx5) h64Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = g64Var.b(i8);
                TLRPC.TL_theme tL_theme = ((g64) h64Var2.f.get(z3 ? 1 : 0)).b;
                k8c k8cVar2 = new k8c(l8c.Q0(l8c.p0(b)));
                j8c c2 = k8cVar2.c(g64Var.a(), b, tL_theme, i, true);
                k8cVar2.u(c2.a);
                j8cVar = c2;
                j = k8cVar2;
            } else {
                i4 = 0;
                SparseArray sparseArray = j.e0;
                j8cVar = sparseArray != null ? (j8c) sparseArray.get(((g64) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (j.b != null) {
                T0 = l8c.T0(new File(j.b), null, strArr);
            } else {
                String str3 = j.d;
                T0 = str3 != null ? l8c.T0(null, str3, strArr) : new SparseIntArray();
            }
            ((g64) arrayList.get(z3 ? 1 : 0)).g = strArr[i4];
            if (j8cVar != null) {
                SparseIntArray clone = T0.clone();
                j8cVar.d(T0, clone);
                s9c s9cVar = h64Var2.c;
                if (s9cVar != null && !TextUtils.isEmpty(s9cVar.b) && (k8cVar = j8cVar.b) != null && k8cVar.b == null && !k8cVar.o()) {
                    j8c.g(clone);
                    int i9 = l8c.Fa;
                    int i10 = j8cVar.c;
                    TL_stars.TL_starGiftUnique h = h64Var2.h();
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = h == null ? null : (TL_stars.starGiftAttributeBackdrop) ygb.i(h.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    float[] fArr = new float[3];
                    if (stargiftattributebackdrop != null) {
                        i10 = stargiftattributebackdrop.center_color;
                    }
                    or2.j(i10 | (-16777216), fArr);
                    float f = fArr[1];
                    if (f > 0.06f) {
                        fArr[1] = Utilities.i(f * 1.6f, 0.7f, 0.4f);
                    }
                    fArr[2] = 0.945f;
                    clone.put(i9, or2.a(fArr));
                }
                T0 = clone;
            }
            SparseIntArray sparseIntArray = l8c.am;
            for (int i11 = i4; i11 < sparseIntArray.size(); i11++) {
                int keyAt = sparseIntArray.keyAt(i11);
                int valueAt = sparseIntArray.valueAt(i11);
                if (T0.indexOfKey(keyAt) < 0 && (indexOfKey2 = T0.indexOfKey(valueAt)) >= 0) {
                    T0.put(keyAt, T0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = l8c.Zl;
            for (int i12 = i4; i12 < iArr.length; i12++) {
                if (T0.indexOfKey(i12) < 0) {
                    T0.put(i12, iArr[i12]);
                }
            }
            this.d = T0;
        }
        if (!TextUtils.isEmpty(oj2.h(this.g))) {
            Drawable drawable2 = this.h;
            i6 = ((e) this.B).currentAccount;
            this.h = s39.e(drawable2, i6, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = fc2.d(this.h, wallPaper, this.j);
        } else {
            if (h64Var2.a) {
                k8c d = h64.d(this.j);
                i5 = ((e) this.B).currentAccount;
                l8c.G(d, h64Var2.g(i5, this.j ? 1 : 0), ((g64) h64Var2.f.get(this.j ? 1 : 0)).g, i7, i4);
                drawable = new ColorDrawable(i3);
            } else {
                int h2 = h(l8c.ye);
                int h3 = h(l8c.ze);
                int h4 = h(l8c.Ae);
                int h5 = h(l8c.Be);
                dv7 dv7Var2 = new dv7();
                dv7Var2.v(h64Var2.k(this.j ? 1 : 0).settings.intensity, dv7Var2.t);
                TLRPC.Document e = h64Var2.e();
                if (dv7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    dv7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    dv7Var2.L.o0(dv7Var2.M);
                    if (dv7Var2.N) {
                        dv7Var2.L.H();
                    }
                }
                dv7Var2.L.c0(xz5.b(e), "80_80", null, null, null, 0);
                dv7Var2.L.M(1);
                dv7Var2.L.L(1);
                dv7Var2.i();
                dv7Var2.q(true, h2, h3, h4, h5);
                dv7Var2.x(i7);
                int f2 = dv7Var2.f();
                boolean z4 = this.j;
                g31 g31Var = new g31((Object) this, (Object) dv7Var2, (byte) 19);
                g64 g64Var2 = (g64) h64Var2.f.get(z4 ? 1 : 0);
                if (g64Var2 == null || g64Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long i13 = h64Var2.i(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = g64Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList2 = starGift.attributes;
                    if (arrayList2 != null && document == null) {
                        int size = arrayList2.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList2.get(i14);
                            int i15 = i14 + 1;
                            int i16 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i16;
                                i14 = i15;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    xz5 b2 = xz5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.c0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new l32((Object) g31Var, i13, (byte) 4);
                    wz5.z().J(imageReceiver2, null);
                }
                h64Var2 = h64Var;
                h64Var2.o(this.j ? 1 : 0, new sx1(this, h64Var2, z2, dv7Var2, f2));
                drawable = dv7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (dv7Var != null) {
                float[] fArr2 = new float[i2];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr2);
                ofFloat.addUpdateListener(new rx1(dv7Var, (byte) 0));
                ofFloat.addListener(new ux1(dv7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof dv7) {
                dv7 dv7Var3 = (dv7) drawable3;
                dv7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new rx1(dv7Var3, (byte) 1));
                ofFloat2.addListener(new vx1(dv7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (h64Var2 != null || this.B.p6 < 0) {
            c = 0;
        } else {
            if (l8c.I.o() == this.j) {
                Q0 = l8c.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (l8c.Q0(string3) != null && !l8c.Q0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (l8c.Q0(string4) != null && l8c.Q0(string4).o()) {
                    str = string4;
                }
                Q0 = this.j ? l8c.Q0(str) : l8c.Q0(str2);
            }
            c = 0;
            l8c.q(Q0, false, this.j);
        }
        int i17 = cn.q(this.h)[c];
        n();
        o();
        p(this.h);
        v(1.0f);
    }

    public final void u() {
        if (this.B.Ka == null) {
            if (this.f != null || this.g != null) {
                if (this.a.isEmpty()) {
                    return;
                }
                if (this.m == yxa.B0) {
                    r();
                    return;
                }
                n();
                o();
                p(this.h);
                v(1.0f);
                return;
            }
            boolean z = yxa.B0;
            boolean z2 = z && !z;
            boolean z3 = this.l;
            if (z2) {
                if (z3 && !this.a.isEmpty()) {
                    r();
                    if (this.e == null) {
                        p(l8c.r0());
                        v(1.0f);
                        return;
                    }
                    return;
                }
            } else if (!z3) {
                if (this.n) {
                    r();
                    return;
                }
                return;
            }
            this.l = z2;
            this.b.clear();
            this.a.clear();
            if (z2) {
                if (a.b != null) {
                    l8c.H(a.b, false);
                }
                n();
                o();
            }
            p(l8c.r0());
            v(1.0f);
        }
    }

    public final void v(float f) {
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.w;
        int i2 = l8c.za;
        int l = l(i2, l8c.Tc);
        int i3 = l8c.Uc;
        int l2 = l(i2, i3);
        int l3 = l(l8c.Ba, i3);
        int l4 = l(l8c.Aa, l8c.Vc);
        if (f != 1.0f) {
            i = or2.f(f, this.u, i);
            l = or2.f(f, this.q, l);
            l2 = or2.f(f, this.r, l2);
            l3 = or2.f(f, this.s, l3);
            l4 = or2.f(f, this.t, l4);
        }
        boolean z = this.x;
        mra mraVar = this.c;
        if (!z) {
            mraVar.i(1).c.a(i);
            mraVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        l8c.B1(l, getDrawable("drawableMsgStickerCheck"));
        l8c.B1(l, getDrawable("drawableMsgStickerClock"));
        l8c.B1(l, getDrawable("drawableMsgStickerHalfCheck"));
        l8c.B1(l, getDrawable("drawableMsgStickerPinned"));
        l8c.B1(l, getDrawable("drawableMsgStickerReplies"));
        l8c.B1(l, getDrawable("drawableMsgStickerViews"));
        l8c.B1(l4, getDrawable("drawableBotInline"));
        l8c.B1(l4, getDrawable("drawableBotLink"));
        l8c.B1(l4, getDrawable("drawableBotLock"));
        l8c.B1(l4, getDrawable("drawable_botInvite"));
        l8c.B1(l4, getDrawable("drawableCommentSticker"));
        l8c.B1(l4, getDrawable("drawableGoIcon"));
        l8c.B1(l4, getDrawable("drawableReplyIcon"));
        l8c.B1(l4, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.v : null;
        mraVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (mraVar.h == bitmap2 && (bitmap2 == null || mraVar.i == f)) {
            return;
        }
        mraVar.h = bitmap2;
        mraVar.i = f;
        mraVar.j++;
    }
}
