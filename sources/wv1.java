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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wv1 implements ule, yc7 {
    public final /* synthetic */ yv1 B;
    public SparseIntArray e;
    public y24 f;
    public m4d g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public boolean m;
    public boolean n;
    public db7 o;
    public db7 p;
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
    public final via c = new via();
    public SparseIntArray d = new SparseIntArray();
    public final Rect z = new Rect();
    public final Rect A = new Rect();
    public boolean j = yle.I.o();

    public wv1(yv1 yv1Var) {
        int i;
        int i2;
        fne fneVar;
        this.B = yv1Var;
        if (q(false)) {
            i = ((e) yv1Var).currentAccount;
            tg2 e = tg2.e(i);
            long j = yv1Var.q6;
            LongSparseArray longSparseArray = e.h;
            fne fneVar2 = (fne) longSparseArray.get(j);
            if (fneVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        fneVar = new fne(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        fneVar = new fne(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        fneVar = new fne(string, null);
                    }
                    fneVar2 = fneVar;
                    longSparseArray.put(j, fneVar2);
                }
                fneVar2 = null;
                longSparseArray.put(j, fneVar2);
            }
            this.f = e.g(fneVar2);
            i2 = ((e) yv1Var).currentAccount;
            m4d c = tg2.e(i2).c(yv1Var.q6);
            this.g = c;
            y24 y24Var = this.f;
            if (y24Var != null || c != null) {
                t(y24Var, c, false);
                nm.h3(new sd((byte) 18));
            }
        }
        u();
        if (ThemeEditorView.p == null) {
            yle.s1(true, true);
            return;
        }
        nm.h3(new sd((byte) 18));
    }

    @Override // ule
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? yle.I.o() : this.j;
    }

    @Override // ule
    public final ColorFilter b() {
        return yle.p3;
    }

    @Override // ule
    public final Paint c(String str) {
        y24 y24Var = this.f;
        HashMap hashMap = this.b;
        if (y24Var != null || this.h != null || this.l) {
            int N0 = yle.N0(str);
            return N0 != 0 ? this.c.c(N0) : (Paint) hashMap.get(str);
        }
        if (this.n && yle.N0(str) == 0) {
            return (Paint) hashMap.get(str);
        }
        return null;
    }

    @Override // ule
    public final via d() {
        return (this.f == null && this.h == null && !this.l) ? yle.X : this.c;
    }

    @Override // ule
    public final boolean e() {
        return apa.B0;
    }

    @Override // ule
    public final int f(int i) {
        return h(i);
    }

    @Override // ule
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : yle.X.e();
    }

    @Override // ule
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // ule
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = yle.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return yle.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = yle.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? yle.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // ule
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // ule
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return yle.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? yle.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final int l(int i, int i2) {
        if (this.x) {
            return -1;
        }
        if (!apa.B0) {
            i = i2;
        }
        return k(i, true);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : yle.r0();
    }

    public final void n() {
        Drawable db7Var;
        this.m = apa.B0;
        for (Map.Entry entry : yle.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    db7Var = new db7(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    db7Var = new db7(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    db7Var = new db7(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    db7Var = new db7(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    db7Var = new db7(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    db7Var = new db7(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    db7Var = new db7(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    db7Var = new db7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    db7Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (db7Var != null) {
                        int intValue = ((Integer) yle.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            yle.B1(yle.u0(intValue, this), db7Var);
                            break;
                        }
                    }
                    break;
            }
            if (db7Var != null) {
                this.a.put((String) entry.getKey(), db7Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : yle.Xl.entrySet()) {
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
            int intValue = ((Integer) yle.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(yle.u0(intValue, this));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(Drawable drawable) {
        float f;
        float f2;
        v87 v87Var;
        Bitmap bitmap;
        int i;
        int i2;
        Drawable drawable2 = drawable;
        if (this.B.La != null) {
            return;
        }
        int i3 = nm.q(drawable2)[0];
        int k = k(yle.Wc, false);
        int i4 = yle.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean z = apa.B0;
        if (z) {
            i3 = so2.l(k(yle.ya, false), k(yle.oa, false));
        }
        this.w = i3;
        if (drawable2 instanceof w92) {
            w92 w92Var = (w92) drawable2;
            f = w92Var.f == null ? w92Var.d : 0.0f;
            drawable2 = w92Var.c(false);
        } else {
            f = 0.0f;
        }
        this.x = !z && ((drawable2 instanceof bp7) || (drawable2 instanceof BitmapDrawable));
        y24 y24Var = this.f;
        boolean z2 = (y24Var == null || y24Var.h() == null || !this.j) ? false : true;
        boolean z3 = this.x;
        this.y = z3;
        if (!z3) {
            f2 = 0.0f;
            v87Var = null;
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
            canvas.drawColor(so2.p(-16777216, (int) (f * 255.0f)));
            v87Var = null;
        } else {
            f2 = 0.0f;
            bp7 bp7Var = (bp7) drawable2;
            bitmap = bp7Var.h;
            int i6 = uwa.W;
            v87Var = new v87((Object) bp7Var, (byte) 28);
            if (z2) {
                bitmap = Bitmap.createBitmap(bitmap);
                new Canvas(bitmap).drawColor(-870178270);
            }
        }
        via viaVar = this.c;
        viaVar.h(bitmap, v87Var);
        viaVar.i(1).c.a(i3);
        viaVar.i(2).c.a(i3);
        if (this.x) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (drawable2 instanceof bp7) {
                if (((bp7) drawable2).s >= f2) {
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
            viaVar.f(1, colorMatrix, ex7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            nm.i(colorMatrix2, 0.26f);
            nm.p2(colorMatrix2, 0.92f);
            viaVar.f(2, colorMatrix2, ex7.d4);
        } else {
            viaVar.f(1, null, ex7.d4);
            viaVar.f(2, null, ex7.d4);
        }
        if (this.y) {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            nm.i(colorMatrix3, 2.5f);
            nm.p2(colorMatrix3, 0.75f);
            i = 3;
            viaVar.f(3, colorMatrix3, 64);
        } else {
            i = 3;
            viaVar.f(3, null, ex7.d4);
        }
        if (k2 == 0) {
            k2 = h(i4);
        }
        viaVar.i(i).c.a(k2);
    }

    public final boolean q(boolean z) {
        k2d k2dVar;
        yv1 yv1Var = this.B;
        if (yv1Var.h != null) {
            return false;
        }
        if (z) {
            return (yv1Var.e != null || (k2dVar = yv1Var.f) == null || k2dVar.bot) ? false : true;
        }
        return true;
    }

    public final void r() {
        for (Map.Entry entry : this.a.entrySet()) {
            int intValue = ((Integer) yle.Wl.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !(entry.getValue() instanceof db7)) {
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
                        yle.B1(yle.u0(intValue, this), (Drawable) entry.getValue());
                        break;
                }
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue2 = ((Integer) yle.Yl.get((String) entry2.getKey())).intValue();
            if (intValue2 >= 0) {
                String str2 = (String) entry2.getKey();
                if (!"paintChatActionText".equals(str2) && !"paintChatBotButton".equals(str2)) {
                    ((Paint) entry2.getValue()).setColor(yle.u0(intValue2, this));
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
    
        if (android.text.TextUtils.equals(tg2.h(r15), tg2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(y24 y24Var, m4d m4dVar, boolean z, Boolean bool, boolean z2) {
        lr5 lr5Var;
        lr5 lr5Var2;
        boolean equals;
        yv1 yv1Var = this.B;
        lr5Var = ((e) yv1Var).parentLayout;
        if (lr5Var == null || yv1Var.La != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        fne fneVar = y24Var != null ? y24Var.c : null;
        y24 y24Var2 = this.f;
        fne fneVar2 = y24Var2 != null ? y24Var2.c : null;
        m4d m4dVar2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (fne.a(fneVar2, fneVar) && this.j == booleanValue) {
                js3 js3Var = tg2.s;
                if (m4dVar != null) {
                    if (m4dVar2 != null) {
                        String str = m4dVar.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(m4dVar2.uploadingImage, str);
                        } else if (m4dVar.id == m4dVar2.id) {
                            if (TextUtils.equals(w92.e(m4dVar.settings), w92.e(m4dVar2.settings))) {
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
        xle B0 = booleanValue ? yle.J : yle.B0();
        kr5 kr5Var = new kr5(B0, B0.c0, B0.o(), !z);
        y24 y24Var3 = this.f;
        if (y24Var3 == null && this.g == null) {
            Drawable r0 = yle.r0();
            this.x = r0 instanceof bp7;
            p(r0);
        } else {
            if (this.x) {
                Drawable drawable = this.h;
                if (drawable instanceof bp7) {
                    this.v = ((bp7) drawable).h;
                    if (y24Var3 != null && y24Var3.h() != null && this.j) {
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
        int i = yle.za;
        this.q = l(i, yle.Tc);
        int i2 = yle.Uc;
        this.r = l(i, i2);
        this.s = l(yle.Ba, i2);
        this.t = l(yle.Aa, yle.Vc);
        if (y24Var != null || m4dVar != null) {
            int i3 = nm.q(this.h)[0];
            this.n = false;
            n();
            o();
        }
        kr5Var.f = false;
        if (yv1Var.q6 < 0) {
            kr5Var.g = false;
        }
        kr5Var.h = new di((Object) this, (Object) y24Var, (Object) m4dVar, z, (byte) 7);
        if (z) {
            kr5Var.k = new sw9((Object) this, (byte) 18);
            kr5Var.i = new tv1(this, b2);
            kr5Var.j = new tv1(this, b);
        } else {
            if (yv1Var.q1 != null) {
                yv1Var.dd();
            }
            kr5Var.h.run();
        }
        kr5Var.e = true;
        kr5Var.m = this;
        kr5Var.l = (short) 250;
        lr5Var2 = ((e) yv1Var).parentLayout;
        ((ActionBarLayout) lr5Var2).e(kr5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(y24 y24Var, m4d m4dVar, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        int i3;
        int i4;
        wle wleVar;
        SparseIntArray T0;
        int indexOfKey2;
        xle xleVar;
        boolean z2;
        Drawable drawable;
        int i5;
        char c;
        xle Q0;
        int i6;
        xle Q02;
        y24 y24Var2 = y24Var;
        yv1 yv1Var = this.B;
        if (yv1Var.La != null) {
            return;
        }
        this.f = y24Var2;
        this.g = m4dVar;
        Drawable backgroundImage = yv1Var.fragmentView != null ? yv1Var.q1.getBackgroundImage() : null;
        bp7 bp7Var = backgroundImage instanceof bp7 ? (bp7) backgroundImage : null;
        int i7 = bp7Var != null ? bp7Var.g : 0;
        if ((y24Var2 == null || y24Var2.a) && m4dVar == null && (indexOfKey = yle.dm.indexOfKey(yle.Wc)) >= 0) {
            yle.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (y24Var2 == null && m4dVar == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = yle.r0();
            if (r0 instanceof bp7) {
                ((bp7) r0).x(i7);
            }
            this.h = null;
            if (yle.I.o() == this.j) {
                Q02 = yle.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (yle.Q0(string) != null && !yle.Q0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (yle.Q0(string2) != null && yle.Q0(string2).o()) {
                    str = string2;
                }
                Q02 = this.j ? yle.Q0(str) : yle.Q0(str2);
            }
            yle.q(Q02, false, this.j);
            p(this.h);
            this.l = false;
            u();
            return;
        }
        this.l = false;
        if (a.b != null) {
            yle.H(a.b, false);
        }
        if (y24Var2 == null) {
            this.d = new SparseIntArray();
            i4 = 0;
            i2 = 2;
            i3 = -16777216;
        } else {
            i = ((e) this.B).currentAccount;
            boolean z3 = this.j;
            i2 = 2;
            ArrayList arrayList = y24Var2.f;
            i3 = -16777216;
            xle j = y24Var2.j(z3 ? 1 : 0);
            if (j == null) {
                int i8 = ((x24) y24Var2.f.get(z3 ? 1 : 0)).d;
                i4 = 0;
                x24 x24Var = (x24) ((wr5) y24Var2.f.get(z3 ? 1 : 0));
                avc b = x24Var.b(i8);
                TLRPC.TL_theme tL_theme = ((x24) y24Var2.f.get(z3 ? 1 : 0)).b;
                xle xleVar2 = new xle(yle.Q0(yle.p0(b)));
                wle c2 = xleVar2.c(x24Var.a(), b, tL_theme, i, true);
                xleVar2.u(c2.a);
                wleVar = c2;
                j = xleVar2;
            } else {
                i4 = 0;
                SparseArray sparseArray = j.e0;
                wleVar = sparseArray != null ? (wle) sparseArray.get(((x24) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (j.b != null) {
                T0 = yle.T0(new File(j.b), null, strArr);
            } else {
                String str3 = j.d;
                T0 = str3 != null ? yle.T0(null, str3, strArr) : new SparseIntArray();
            }
            ((x24) arrayList.get(z3 ? 1 : 0)).g = strArr[i4];
            if (wleVar != null) {
                SparseIntArray clone = T0.clone();
                wleVar.d(T0, clone);
                fne fneVar = y24Var2.c;
                if (fneVar != null && !TextUtils.isEmpty(fneVar.b) && (xleVar = wleVar.b) != null && xleVar.b == null && !xleVar.o()) {
                    wle.g(clone);
                    int i9 = yle.Fa;
                    int i10 = wleVar.c;
                    TL_stars.TL_starGiftUnique h = y24Var2.h();
                    jsc jscVar = h == null ? null : (jsc) h7b.i(h.attributes, jsc.class);
                    float[] fArr = new float[3];
                    if (jscVar != null) {
                        i10 = jscVar.center_color;
                    }
                    so2.j(i10 | (-16777216), fArr);
                    float f = fArr[1];
                    if (f > 0.06f) {
                        fArr[1] = Utilities.i(f * 1.6f, 0.7f, 0.4f);
                    }
                    fArr[2] = 0.945f;
                    clone.put(i9, so2.a(fArr));
                }
                T0 = clone;
            }
            SparseIntArray sparseIntArray = yle.am;
            for (int i11 = i4; i11 < sparseIntArray.size(); i11++) {
                int keyAt = sparseIntArray.keyAt(i11);
                int valueAt = sparseIntArray.valueAt(i11);
                if (T0.indexOfKey(keyAt) < 0 && (indexOfKey2 = T0.indexOfKey(valueAt)) >= 0) {
                    T0.put(keyAt, T0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = yle.Zl;
            for (int i12 = i4; i12 < iArr.length; i12++) {
                if (T0.indexOfKey(i12) < 0) {
                    T0.put(i12, iArr[i12]);
                }
            }
            this.d = T0;
        }
        if (!TextUtils.isEmpty(tg2.h(this.g))) {
            Drawable drawable2 = this.h;
            i6 = ((e) this.B).currentAccount;
            this.h = tw8.e(drawable2, i6, this.g, this.j);
        } else if (m4dVar != null) {
            this.h = w92.d(this.h, m4dVar, this.j);
        } else {
            if (y24Var2.a) {
                xle d = y24.d(this.j);
                i5 = ((e) this.B).currentAccount;
                yle.G(d, y24Var2.g(i5, this.j ? 1 : 0), ((x24) y24Var2.f.get(this.j ? 1 : 0)).g, i7, i4);
                drawable = new ColorDrawable(i3);
            } else {
                int h2 = h(yle.ye);
                int h3 = h(yle.ze);
                int h4 = h(yle.Ae);
                int h5 = h(yle.Be);
                bp7 bp7Var2 = new bp7();
                bp7Var2.v(y24Var2.k(this.j ? 1 : 0).settings.intensity, bp7Var2.t);
                TLRPC.Document e = y24Var2.e();
                if (bp7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    bp7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    bp7Var2.L.n0(bp7Var2.M);
                    if (bp7Var2.N) {
                        bp7Var2.L.H();
                    }
                }
                bp7Var2.L.b0(au5.b(e), "80_80", null, null, null, 0);
                bp7Var2.L.M(1);
                bp7Var2.L.L(1);
                bp7Var2.i();
                bp7Var2.q(true, h2, h3, h4, h5);
                bp7Var2.x(i7);
                int f2 = bp7Var2.f();
                boolean z4 = this.j;
                z11 z11Var = new z11((Object) this, (Object) bp7Var2, (byte) 19);
                x24 x24Var2 = (x24) y24Var2.f.get(z4 ? 1 : 0);
                if (x24Var2 == null || x24Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long i13 = y24Var2.i(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = x24Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<xrc> arrayList2 = starGift.attributes;
                    if (arrayList2 != null && document == null) {
                        int size = arrayList2.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            xrc xrcVar = arrayList2.get(i14);
                            int i15 = i14 + 1;
                            int i16 = size;
                            xrc xrcVar2 = xrcVar;
                            if (xrcVar2 instanceof psc) {
                                document = ((psc) xrcVar2).document;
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
                    au5 b2 = au5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.b0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new k12((Object) z11Var, i13, (byte) 4);
                    zt5.z().J(imageReceiver2, null);
                }
                y24Var2 = y24Var;
                y24Var2.o(this.j ? 1 : 0, new uv1(this, y24Var2, z2, bp7Var2, f2));
                drawable = bp7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (bp7Var != null) {
                float[] fArr2 = new float[i2];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr2);
                byte b3 = 0;
                ofFloat.addUpdateListener(new sv1(bp7Var, b3));
                ofFloat.addListener(new vv1(bp7Var, b3));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof bp7) {
                bp7 bp7Var3 = (bp7) drawable3;
                bp7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                byte b4 = 1;
                ofFloat2.addUpdateListener(new sv1(bp7Var3, b4));
                ofFloat2.addListener(new vv1(bp7Var3, b4));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (y24Var2 != null || this.B.q6 < 0) {
            c = 0;
        } else {
            if (yle.I.o() == this.j) {
                Q0 = yle.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (yle.Q0(string3) != null && !yle.Q0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (yle.Q0(string4) != null && yle.Q0(string4).o()) {
                    str = string4;
                }
                Q0 = this.j ? yle.Q0(str) : yle.Q0(str2);
            }
            c = 0;
            yle.q(Q0, false, this.j);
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
                if (this.m == apa.B0) {
                    r();
                    return;
                }
                n();
                o();
                p(this.h);
                v(1.0f);
                return;
            }
            boolean z = apa.B0;
            boolean z2 = z && !z;
            boolean z3 = this.l;
            if (z2) {
                if (z3 && !this.a.isEmpty()) {
                    r();
                    if (this.e == null) {
                        p(yle.r0());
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
                    yle.H(a.b, false);
                }
                n();
                o();
            }
            p(yle.r0());
            v(1.0f);
        }
    }

    public final void v(float f) {
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.w;
        int i2 = yle.za;
        int l = l(i2, yle.Tc);
        int i3 = yle.Uc;
        int l2 = l(i2, i3);
        int l3 = l(yle.Ba, i3);
        int l4 = l(yle.Aa, yle.Vc);
        if (f != 1.0f) {
            i = so2.f(f, this.u, i);
            l = so2.f(f, this.q, l);
            l2 = so2.f(f, this.r, l2);
            l3 = so2.f(f, this.s, l3);
            l4 = so2.f(f, this.t, l4);
        }
        boolean z = this.x;
        via viaVar = this.c;
        if (!z) {
            viaVar.i(1).c.a(i);
            viaVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        yle.B1(l, getDrawable("drawableMsgStickerCheck"));
        yle.B1(l, getDrawable("drawableMsgStickerClock"));
        yle.B1(l, getDrawable("drawableMsgStickerHalfCheck"));
        yle.B1(l, getDrawable("drawableMsgStickerPinned"));
        yle.B1(l, getDrawable("drawableMsgStickerReplies"));
        yle.B1(l, getDrawable("drawableMsgStickerViews"));
        yle.B1(l4, getDrawable("drawableBotInline"));
        yle.B1(l4, getDrawable("drawableBotLink"));
        yle.B1(l4, getDrawable("drawableBotLock"));
        yle.B1(l4, getDrawable("drawable_botInvite"));
        yle.B1(l4, getDrawable("drawableCommentSticker"));
        yle.B1(l4, getDrawable("drawableGoIcon"));
        yle.B1(l4, getDrawable("drawableReplyIcon"));
        yle.B1(l4, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.v : null;
        viaVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (viaVar.h == bitmap2 && (bitmap2 == null || viaVar.i == f)) {
            return;
        }
        viaVar.h = bitmap2;
        viaVar.i = f;
        viaVar.j++;
    }
}
