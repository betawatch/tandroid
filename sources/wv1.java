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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wv1 implements wie, sb7 {
    public final /* synthetic */ yv1 B;
    public SparseIntArray e;
    public x24 f;
    public s1d g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public boolean m;
    public boolean n;
    public x97 o;
    public x97 p;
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
    public final bha c = new bha();
    public SparseIntArray d = new SparseIntArray();
    public final Rect z = new Rect();
    public final Rect A = new Rect();
    public boolean j = aje.I.o();

    public wv1(yv1 yv1Var) {
        int i;
        int i2;
        hke hkeVar;
        this.B = yv1Var;
        if (q(false)) {
            i = ((e) yv1Var).currentAccount;
            sg2 e = sg2.e(i);
            long j = yv1Var.q6;
            LongSparseArray longSparseArray = e.h;
            hke hkeVar2 = (hke) longSparseArray.get(j);
            if (hkeVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        hkeVar = new hke(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        hkeVar = new hke(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        hkeVar = new hke(string, null);
                    }
                    hkeVar2 = hkeVar;
                    longSparseArray.put(j, hkeVar2);
                }
                hkeVar2 = null;
                longSparseArray.put(j, hkeVar2);
            }
            this.f = e.g(hkeVar2);
            i2 = ((e) yv1Var).currentAccount;
            s1d c = sg2.e(i2).c(yv1Var.q6);
            this.g = c;
            x24 x24Var = this.f;
            if (x24Var != null || c != null) {
                t(x24Var, c, false);
                nm.h3(new sd((byte) 18));
            }
        }
        u();
        if (ThemeEditorView.p == null) {
            aje.s1(true, true);
            return;
        }
        nm.h3(new sd((byte) 18));
    }

    @Override // wie
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? aje.I.o() : this.j;
    }

    @Override // wie
    public final ColorFilter b() {
        return aje.p3;
    }

    @Override // wie
    public final Paint c(String str) {
        x24 x24Var = this.f;
        HashMap hashMap = this.b;
        if (x24Var != null || this.h != null || this.l) {
            int N0 = aje.N0(str);
            return N0 != 0 ? this.c.c(N0) : (Paint) hashMap.get(str);
        }
        if (this.n && aje.N0(str) == 0) {
            return (Paint) hashMap.get(str);
        }
        return null;
    }

    @Override // wie
    public final bha d() {
        return (this.f == null && this.h == null && !this.l) ? aje.X : this.c;
    }

    @Override // wie
    public final boolean e() {
        return fna.B0;
    }

    @Override // wie
    public final int f(int i) {
        return h(i);
    }

    @Override // wie
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : aje.X.e();
    }

    @Override // wie
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // wie
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = aje.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return aje.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = aje.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? aje.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // wie
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // wie
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return aje.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? aje.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final int l(int i, int i2) {
        if (this.x) {
            return -1;
        }
        if (!fna.B0) {
            i = i2;
        }
        return k(i, true);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : aje.r0();
    }

    public final void n() {
        Drawable x97Var;
        this.m = fna.B0;
        for (Map.Entry entry : aje.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    x97Var = new x97(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    x97Var = new x97(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    x97Var = new x97(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    x97Var = new x97(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    x97Var = new x97(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    x97Var = new x97(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    x97Var = new x97(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    x97Var = new x97(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    x97Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (x97Var != null) {
                        int intValue = ((Integer) aje.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            aje.B1(aje.u0(intValue, this), x97Var);
                            break;
                        }
                    }
                    break;
            }
            if (x97Var != null) {
                this.a.put((String) entry.getKey(), x97Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : aje.Xl.entrySet()) {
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
            int intValue = ((Integer) aje.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(aje.u0(intValue, this));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(Drawable drawable) {
        float f;
        float f2;
        p77 p77Var;
        Bitmap bitmap;
        int i;
        int i2;
        Drawable drawable2 = drawable;
        if (this.B.La != null) {
            return;
        }
        int i3 = nm.q(drawable2)[0];
        int k = k(aje.Wc, false);
        int i4 = aje.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean z = fna.B0;
        if (z) {
            i3 = ro2.l(k(aje.ya, false), k(aje.oa, false));
        }
        this.w = i3;
        if (drawable2 instanceof v92) {
            v92 v92Var = (v92) drawable2;
            f = v92Var.f == null ? v92Var.d : 0.0f;
            drawable2 = v92Var.c(false);
        } else {
            f = 0.0f;
        }
        this.x = !z && ((drawable2 instanceof wn7) || (drawable2 instanceof BitmapDrawable));
        x24 x24Var = this.f;
        boolean z2 = (x24Var == null || x24Var.h() == null || !this.j) ? false : true;
        boolean z3 = this.x;
        this.y = z3;
        if (!z3) {
            f2 = 0.0f;
            p77Var = null;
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
            canvas.drawColor(ro2.p(-16777216, (int) (f * 255.0f)));
            p77Var = null;
        } else {
            f2 = 0.0f;
            wn7 wn7Var = (wn7) drawable2;
            bitmap = wn7Var.h;
            int i6 = zua.W;
            p77Var = new p77((Object) wn7Var, (byte) 28);
            if (z2) {
                bitmap = Bitmap.createBitmap(bitmap);
                new Canvas(bitmap).drawColor(-870178270);
            }
        }
        bha bhaVar = this.c;
        bhaVar.h(bitmap, p77Var);
        bhaVar.i(1).c.a(i3);
        bhaVar.i(2).c.a(i3);
        if (this.x) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (drawable2 instanceof wn7) {
                if (((wn7) drawable2).s >= f2) {
                    colorMatrix.setSaturation(1.6f);
                    nm.p2(colorMatrix, this.j ? 0.97f : 0.92f);
                    nm.h(colorMatrix, this.j ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    nm.p2(colorMatrix, this.j ? 0.4f : 0.8f);
                    nm.h(colorMatrix, this.j ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                nm.p2(colorMatrix, this.j ? 0.9f : 0.84f);
                nm.h(colorMatrix, this.j ? 0.04f : 0.06f);
            }
            bhaVar.f(1, colorMatrix, yv7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            nm.i(colorMatrix2, 0.26f);
            nm.p2(colorMatrix2, 0.92f);
            bhaVar.f(2, colorMatrix2, yv7.d4);
        } else {
            bhaVar.f(1, null, yv7.d4);
            bhaVar.f(2, null, yv7.d4);
        }
        if (this.y) {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            nm.i(colorMatrix3, 2.5f);
            nm.p2(colorMatrix3, 0.75f);
            i = 3;
            bhaVar.f(3, colorMatrix3, 64);
        } else {
            i = 3;
            bhaVar.f(3, null, yv7.d4);
        }
        if (k2 == 0) {
            k2 = h(i4);
        }
        bhaVar.i(i).c.a(k2);
    }

    public final boolean q(boolean z) {
        qzc qzcVar;
        yv1 yv1Var = this.B;
        if (yv1Var.h != null) {
            return false;
        }
        if (z) {
            return (yv1Var.e != null || (qzcVar = yv1Var.f) == null || qzcVar.bot) ? false : true;
        }
        return true;
    }

    public final void r() {
        for (Map.Entry entry : this.a.entrySet()) {
            int intValue = ((Integer) aje.Wl.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !(entry.getValue() instanceof x97)) {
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
                        aje.B1(aje.u0(intValue, this), (Drawable) entry.getValue());
                        break;
                }
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue2 = ((Integer) aje.Yl.get((String) entry2.getKey())).intValue();
            if (intValue2 >= 0) {
                String str2 = (String) entry2.getKey();
                if (!"paintChatActionText".equals(str2) && !"paintChatBotButton".equals(str2)) {
                    ((Paint) entry2.getValue()).setColor(aje.u0(intValue2, this));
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
    
        if (android.text.TextUtils.equals(sg2.h(r15), sg2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(x24 x24Var, s1d s1dVar, boolean z, Boolean bool, boolean z2) {
        jr5 jr5Var;
        jr5 jr5Var2;
        boolean equals;
        yv1 yv1Var = this.B;
        jr5Var = ((e) yv1Var).parentLayout;
        if (jr5Var == null || yv1Var.La != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        hke hkeVar = x24Var != null ? x24Var.c : null;
        x24 x24Var2 = this.f;
        hke hkeVar2 = x24Var2 != null ? x24Var2.c : null;
        s1d s1dVar2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (hke.a(hkeVar2, hkeVar) && this.j == booleanValue) {
                is3 is3Var = sg2.s;
                if (s1dVar != null) {
                    if (s1dVar2 != null) {
                        String str = s1dVar.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(s1dVar2.uploadingImage, str);
                        } else if (s1dVar.id == s1dVar2.id) {
                            if (TextUtils.equals(v92.e(s1dVar.settings), v92.e(s1dVar2.settings))) {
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
        zie B0 = booleanValue ? aje.J : aje.B0();
        ir5 ir5Var = new ir5(B0, B0.c0, B0.o(), !z);
        x24 x24Var3 = this.f;
        if (x24Var3 == null && this.g == null) {
            Drawable r0 = aje.r0();
            this.x = r0 instanceof wn7;
            p(r0);
        } else {
            if (this.x) {
                Drawable drawable = this.h;
                if (drawable instanceof wn7) {
                    this.v = ((wn7) drawable).h;
                    if (x24Var3 != null && x24Var3.h() != null && this.j) {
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
        int i = aje.za;
        this.q = l(i, aje.Tc);
        int i2 = aje.Uc;
        this.r = l(i, i2);
        this.s = l(aje.Ba, i2);
        this.t = l(aje.Aa, aje.Vc);
        if (x24Var != null || s1dVar != null) {
            int i3 = nm.q(this.h)[0];
            this.n = false;
            n();
            o();
        }
        ir5Var.f = false;
        if (yv1Var.q6 < 0) {
            ir5Var.g = false;
        }
        ir5Var.h = new di((Object) this, (Object) x24Var, (Object) s1dVar, z, (byte) 7);
        if (z) {
            ir5Var.k = new yu9((Object) this, (byte) 18);
            ir5Var.i = new tv1(this, b2);
            ir5Var.j = new tv1(this, b);
        } else {
            if (yv1Var.q1 != null) {
                yv1Var.bd();
            }
            ir5Var.h.run();
        }
        ir5Var.e = true;
        ir5Var.m = this;
        ir5Var.l = (short) 250;
        jr5Var2 = ((e) yv1Var).parentLayout;
        ((ActionBarLayout) jr5Var2).e(ir5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(x24 x24Var, s1d s1dVar, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        int i3;
        int i4;
        yie yieVar;
        SparseIntArray T0;
        int indexOfKey2;
        zie zieVar;
        boolean z2;
        Drawable drawable;
        int i5;
        char c;
        zie Q0;
        int i6;
        zie Q02;
        x24 x24Var2 = x24Var;
        yv1 yv1Var = this.B;
        if (yv1Var.La != null) {
            return;
        }
        this.f = x24Var2;
        this.g = s1dVar;
        Drawable backgroundImage = yv1Var.fragmentView != null ? yv1Var.q1.getBackgroundImage() : null;
        wn7 wn7Var = backgroundImage instanceof wn7 ? (wn7) backgroundImage : null;
        int i7 = wn7Var != null ? wn7Var.g : 0;
        if ((x24Var2 == null || x24Var2.a) && s1dVar == null && (indexOfKey = aje.dm.indexOfKey(aje.Wc)) >= 0) {
            aje.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (x24Var2 == null && s1dVar == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = aje.r0();
            if (r0 instanceof wn7) {
                ((wn7) r0).x(i7);
            }
            this.h = null;
            if (aje.I.o() == this.j) {
                Q02 = aje.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (aje.Q0(string) != null && !aje.Q0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (aje.Q0(string2) != null && aje.Q0(string2).o()) {
                    str = string2;
                }
                Q02 = this.j ? aje.Q0(str) : aje.Q0(str2);
            }
            aje.q(Q02, false, this.j);
            p(this.h);
            this.l = false;
            u();
            return;
        }
        this.l = false;
        if (a.b != null) {
            aje.H(a.b, false);
        }
        if (x24Var2 == null) {
            this.d = new SparseIntArray();
            i4 = 0;
            i2 = 2;
            i3 = -16777216;
        } else {
            i = ((e) this.B).currentAccount;
            boolean z3 = this.j;
            i2 = 2;
            ArrayList arrayList = x24Var2.f;
            i3 = -16777216;
            zie j = x24Var2.j(z3 ? 1 : 0);
            if (j == null) {
                int i8 = ((w24) x24Var2.f.get(z3 ? 1 : 0)).d;
                i4 = 0;
                w24 w24Var = (w24) ((ur5) x24Var2.f.get(z3 ? 1 : 0));
                hsc b = w24Var.b(i8);
                TLRPC.TL_theme tL_theme = ((w24) x24Var2.f.get(z3 ? 1 : 0)).b;
                zie zieVar2 = new zie(aje.Q0(aje.p0(b)));
                yie c2 = zieVar2.c(w24Var.a(), b, tL_theme, i, true);
                zieVar2.u(c2.a);
                yieVar = c2;
                j = zieVar2;
            } else {
                i4 = 0;
                SparseArray sparseArray = j.e0;
                yieVar = sparseArray != null ? (yie) sparseArray.get(((w24) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (j.b != null) {
                T0 = aje.T0(new File(j.b), null, strArr);
            } else {
                String str3 = j.d;
                T0 = str3 != null ? aje.T0(null, str3, strArr) : new SparseIntArray();
            }
            ((w24) arrayList.get(z3 ? 1 : 0)).g = strArr[i4];
            if (yieVar != null) {
                SparseIntArray clone = T0.clone();
                yieVar.d(T0, clone);
                hke hkeVar = x24Var2.c;
                if (hkeVar != null && !TextUtils.isEmpty(hkeVar.b) && (zieVar = yieVar.b) != null && zieVar.b == null && !zieVar.o()) {
                    yie.g(clone);
                    int i9 = aje.Fa;
                    int i10 = yieVar.c;
                    TL_stars.TL_starGiftUnique h = x24Var2.h();
                    rpc rpcVar = h == null ? null : (rpc) o5b.i(h.attributes, rpc.class);
                    float[] fArr = new float[3];
                    if (rpcVar != null) {
                        i10 = rpcVar.center_color;
                    }
                    ro2.j(i10 | (-16777216), fArr);
                    float f = fArr[1];
                    if (f > 0.06f) {
                        fArr[1] = Utilities.i(f * 1.6f, 0.7f, 0.4f);
                    }
                    fArr[2] = 0.945f;
                    clone.put(i9, ro2.a(fArr));
                }
                T0 = clone;
            }
            SparseIntArray sparseIntArray = aje.am;
            for (int i11 = i4; i11 < sparseIntArray.size(); i11++) {
                int keyAt = sparseIntArray.keyAt(i11);
                int valueAt = sparseIntArray.valueAt(i11);
                if (T0.indexOfKey(keyAt) < 0 && (indexOfKey2 = T0.indexOfKey(valueAt)) >= 0) {
                    T0.put(keyAt, T0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = aje.Zl;
            for (int i12 = i4; i12 < iArr.length; i12++) {
                if (T0.indexOfKey(i12) < 0) {
                    T0.put(i12, iArr[i12]);
                }
            }
            this.d = T0;
        }
        if (!TextUtils.isEmpty(sg2.h(this.g))) {
            Drawable drawable2 = this.h;
            i6 = ((e) this.B).currentAccount;
            this.h = av8.e(drawable2, i6, this.g, this.j);
        } else if (s1dVar != null) {
            this.h = v92.d(this.h, s1dVar, this.j);
        } else {
            if (x24Var2.a) {
                zie d = x24.d(this.j);
                i5 = ((e) this.B).currentAccount;
                aje.G(d, x24Var2.g(i5, this.j ? 1 : 0), ((w24) x24Var2.f.get(this.j ? 1 : 0)).g, i7, i4);
                drawable = new ColorDrawable(i3);
            } else {
                int h2 = h(aje.ye);
                int h3 = h(aje.ze);
                int h4 = h(aje.Ae);
                int h5 = h(aje.Be);
                wn7 wn7Var2 = new wn7();
                wn7Var2.v(x24Var2.k(this.j ? 1 : 0).settings.intensity, wn7Var2.t);
                TLRPC.Document e = x24Var2.e();
                if (wn7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    wn7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    wn7Var2.L.n0(wn7Var2.M);
                    if (wn7Var2.N) {
                        wn7Var2.L.H();
                    }
                }
                wn7Var2.L.b0(yt5.b(e), "80_80", null, null, null, 0);
                wn7Var2.L.M(1);
                wn7Var2.L.L(1);
                wn7Var2.i();
                wn7Var2.q(true, h2, h3, h4, h5);
                wn7Var2.x(i7);
                int f2 = wn7Var2.f();
                boolean z4 = this.j;
                y11 y11Var = new y11((Object) this, (Object) wn7Var2, (byte) 19);
                w24 w24Var2 = (w24) x24Var2.f.get(z4 ? 1 : 0);
                if (w24Var2 == null || w24Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long i13 = x24Var2.i(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = w24Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<fpc> arrayList2 = starGift.attributes;
                    if (arrayList2 != null && document == null) {
                        int size = arrayList2.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            fpc fpcVar = arrayList2.get(i14);
                            int i15 = i14 + 1;
                            int i16 = size;
                            fpc fpcVar2 = fpcVar;
                            if (fpcVar2 instanceof xpc) {
                                document = ((xpc) fpcVar2).document;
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
                    yt5 b2 = yt5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.b0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new j12((Object) y11Var, i13, (byte) 4);
                    xt5.z().J(imageReceiver2, null);
                }
                x24Var2 = x24Var;
                x24Var2.o(this.j ? 1 : 0, new uv1(this, x24Var2, z2, wn7Var2, f2));
                drawable = wn7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (wn7Var != null) {
                float[] fArr2 = new float[i2];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr2);
                byte b3 = 0;
                ofFloat.addUpdateListener(new sv1(wn7Var, b3));
                ofFloat.addListener(new vv1(wn7Var, b3));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof wn7) {
                wn7 wn7Var3 = (wn7) drawable3;
                wn7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                byte b4 = 1;
                ofFloat2.addUpdateListener(new sv1(wn7Var3, b4));
                ofFloat2.addListener(new vv1(wn7Var3, b4));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (x24Var2 != null || this.B.q6 < 0) {
            c = 0;
        } else {
            if (aje.I.o() == this.j) {
                Q0 = aje.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (aje.Q0(string3) != null && !aje.Q0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (aje.Q0(string4) != null && aje.Q0(string4).o()) {
                    str = string4;
                }
                Q0 = this.j ? aje.Q0(str) : aje.Q0(str2);
            }
            c = 0;
            aje.q(Q0, false, this.j);
        }
        int i17 = nm.q(this.h)[c];
        n();
        o();
        p(this.h);
        v(1.0f);
    }

    public final void u() {
        if (this.B.La == null) {
            if (this.f != null || this.g != null) {
                if (this.a.isEmpty()) {
                    return;
                }
                if (this.m == fna.B0) {
                    r();
                    return;
                }
                n();
                o();
                p(this.h);
                v(1.0f);
                return;
            }
            boolean z = fna.B0;
            boolean z2 = z && !z;
            boolean z3 = this.l;
            if (z2) {
                if (z3 && !this.a.isEmpty()) {
                    r();
                    if (this.e == null) {
                        p(aje.r0());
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
                    aje.H(a.b, false);
                }
                n();
                o();
            }
            p(aje.r0());
            v(1.0f);
        }
    }

    public final void v(float f) {
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.w;
        int i2 = aje.za;
        int l = l(i2, aje.Tc);
        int i3 = aje.Uc;
        int l2 = l(i2, i3);
        int l3 = l(aje.Ba, i3);
        int l4 = l(aje.Aa, aje.Vc);
        if (f != 1.0f) {
            i = ro2.f(f, this.u, i);
            l = ro2.f(f, this.q, l);
            l2 = ro2.f(f, this.r, l2);
            l3 = ro2.f(f, this.s, l3);
            l4 = ro2.f(f, this.t, l4);
        }
        boolean z = this.x;
        bha bhaVar = this.c;
        if (!z) {
            bhaVar.i(1).c.a(i);
            bhaVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        aje.B1(l, getDrawable("drawableMsgStickerCheck"));
        aje.B1(l, getDrawable("drawableMsgStickerClock"));
        aje.B1(l, getDrawable("drawableMsgStickerHalfCheck"));
        aje.B1(l, getDrawable("drawableMsgStickerPinned"));
        aje.B1(l, getDrawable("drawableMsgStickerReplies"));
        aje.B1(l, getDrawable("drawableMsgStickerViews"));
        aje.B1(l4, getDrawable("drawableBotInline"));
        aje.B1(l4, getDrawable("drawableBotLink"));
        aje.B1(l4, getDrawable("drawableBotLock"));
        aje.B1(l4, getDrawable("drawable_botInvite"));
        aje.B1(l4, getDrawable("drawableCommentSticker"));
        aje.B1(l4, getDrawable("drawableGoIcon"));
        aje.B1(l4, getDrawable("drawableReplyIcon"));
        aje.B1(l4, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.v : null;
        bhaVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (bhaVar.h == bitmap2 && (bitmap2 == null || bhaVar.i == f)) {
            return;
        }
        bhaVar.h = bitmap2;
        bhaVar.i = f;
        bhaVar.j++;
    }
}
