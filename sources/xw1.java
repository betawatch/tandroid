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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xw1 implements f6c, rh7 {
    public SparseIntArray e;
    public a54 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public sf7 m;
    public sf7 n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Bitmap t;
    public int u;
    public boolean v;
    public boolean w;
    public final /* synthetic */ zw1 z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final vpa c = new vpa();
    public SparseIntArray d = new SparseIntArray();
    public final Rect x = new Rect();
    public final Rect y = new Rect();
    public boolean j = j6c.I.o();

    public xw1(zw1 zw1Var) {
        int i;
        int i2;
        r7c r7cVar;
        this.z = zw1Var;
        if (q(false)) {
            i = ((e) zw1Var).currentAccount;
            ki2 e = ki2.e(i);
            long j = zw1Var.o6;
            LongSparseArray longSparseArray = e.h;
            r7c r7cVar2 = (r7c) longSparseArray.get(j);
            if (r7cVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        r7cVar = new r7c(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        r7cVar = new r7c(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        r7cVar = new r7c(string, null);
                    }
                    r7cVar2 = r7cVar;
                    longSparseArray.put(j, r7cVar2);
                }
                r7cVar2 = null;
                longSparseArray.put(j, r7cVar2);
            }
            this.f = e.g(r7cVar2);
            i2 = ((e) zw1Var).currentAccount;
            TLRPC.WallPaper c = ki2.e(i2).c(zw1Var.o6);
            this.g = c;
            a54 a54Var = this.f;
            if (a54Var != null || c != null) {
                s(a54Var, c, false);
                cm.f3(new vc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            j6c.r1(true, true);
            return;
        }
        cm.f3(new vc((byte) 18));
    }

    @Override // f6c
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? j6c.I.o() : this.j;
    }

    @Override // f6c
    public final ColorFilter b() {
        return j6c.p3;
    }

    @Override // f6c
    public final Paint c(String str) {
        if (this.f == null && this.h == null && !this.l) {
            return null;
        }
        int i = j6c.a;
        int i2 = 0;
        if (str != null) {
            switch (str) {
                case "paintChatMessageBackgroundSelected":
                    i2 = 3;
                    break;
                case "paintChatActionBackground":
                    i2 = 1;
                    break;
                case "paintChatActionBackgroundSelected":
                    i2 = 2;
                    break;
            }
        }
        return i2 != 0 ? this.c.c(i2) : (Paint) this.b.get(str);
    }

    @Override // f6c
    public final vpa d() {
        return (this.f == null && this.h == null && !this.l) ? j6c.X : this.c;
    }

    @Override // f6c
    public final boolean e() {
        return this.z.X7();
    }

    @Override // f6c
    public final int f(int i) {
        return i(i);
    }

    @Override // f6c
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : j6c.X.e();
    }

    @Override // f6c
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // f6c
    public final int i(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = j6c.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return j6c.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = j6c.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? j6c.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // f6c
    public final void j(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // f6c
    public final int k(int i) {
        return l(i, false);
    }

    public final int l(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return j6c.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? j6c.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : j6c.q0();
    }

    public final void n() {
        Drawable sf7Var;
        for (Map.Entry entry : j6c.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    sf7Var = new sf7(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    sf7Var = new sf7(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    sf7Var = new sf7(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    sf7Var = new sf7(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    sf7Var = new sf7(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    sf7Var = new sf7(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    sf7Var = new sf7(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    sf7Var = new sf7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    sf7Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (sf7Var != null) {
                        int intValue = ((Integer) j6c.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            j6c.A1(i(intValue), sf7Var);
                            break;
                        }
                    }
                    break;
            }
            if (sf7Var != null) {
                this.a.put((String) entry.getKey(), sf7Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : j6c.Xl.entrySet()) {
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
            int intValue = ((Integer) j6c.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(i(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(Drawable drawable) {
        float f;
        boolean z;
        float f2;
        kf8 kf8Var;
        Bitmap bitmap;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        Drawable drawable2 = drawable;
        zw1 zw1Var = this.z;
        if (zw1Var.Ia != null) {
            return;
        }
        int i3 = cm.q(drawable2)[0];
        int l = l(j6c.Wc, false);
        int i4 = j6c.sd;
        int l2 = l(i4, false);
        if (l != 0 && this.g == null) {
            i3 = l;
        }
        boolean X7 = zw1Var.X7();
        if (X7) {
            i3 = lq2.k(l(j6c.ya, false), l(j6c.oa, false));
        }
        this.u = i3;
        if (drawable2 instanceof eb2) {
            eb2 eb2Var = (eb2) drawable2;
            f = eb2Var.f == null ? eb2Var.d : 0.0f;
            drawable2 = eb2Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !X7 && ((drawable2 instanceof rt7) || (drawable2 instanceof BitmapDrawable));
        this.v = z2;
        a54 a54Var = this.f;
        if (a54Var != null) {
            TLRPC.ChatTheme chatTheme = a54Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    if (tL_starGiftUnique != null && this.j) {
                        z = true;
                        this.w = z2;
                        if (!z2) {
                            f2 = 0.0f;
                            kf8Var = null;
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
                            Rect rect = this.x;
                            rect.set(0, 0, width, height);
                            Rect rect2 = this.y;
                            rect2.set(0, 0, i5, i2);
                            canvas.drawBitmap(bitmap2, rect, rect2, (Paint) null);
                            Utilities.blurBitmap(bitmap, 3);
                            canvas.drawColor(lq2.o(-16777216, (int) (f * 255.0f)));
                            kf8Var = null;
                        } else {
                            f2 = 0.0f;
                            rt7 rt7Var = (rt7) drawable2;
                            bitmap = rt7Var.h;
                            int i6 = l4b.W;
                            kf8Var = new kf8(rt7Var, (byte) 25);
                            if (z) {
                                bitmap = Bitmap.createBitmap(bitmap);
                                new Canvas(bitmap).drawColor(-870178270);
                            }
                        }
                        vpa vpaVar = this.c;
                        vpaVar.h(bitmap, kf8Var);
                        vpaVar.i(1).c.a(i3);
                        vpaVar.i(2).c.a(i3);
                        if (this.v) {
                            ColorMatrix colorMatrix = new ColorMatrix();
                            if (drawable2 instanceof rt7) {
                                if (((rt7) drawable2).s >= f2) {
                                    colorMatrix.setSaturation(1.6f);
                                    cm.o2(colorMatrix, this.j ? 0.97f : 0.92f);
                                    cm.h(colorMatrix, this.j ? 0.12f : -0.06f);
                                } else {
                                    colorMatrix.setSaturation(1.1f);
                                    cm.o2(colorMatrix, this.j ? 0.4f : 0.8f);
                                    cm.h(colorMatrix, this.j ? 0.08f : -0.06f);
                                }
                            } else {
                                colorMatrix.setSaturation(1.6f);
                                cm.o2(colorMatrix, this.j ? 0.9f : 0.84f);
                                cm.h(colorMatrix, this.j ? 0.04f : 0.06f);
                            }
                            vpaVar.f(1, colorMatrix, v18.d4);
                            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                            cm.i(colorMatrix2, 0.26f);
                            cm.o2(colorMatrix2, 0.92f);
                            vpaVar.f(2, colorMatrix2, v18.d4);
                        } else {
                            vpaVar.f(1, null, v18.d4);
                            vpaVar.f(2, null, v18.d4);
                        }
                        if (this.w) {
                            ColorMatrix colorMatrix3 = new ColorMatrix();
                            cm.i(colorMatrix3, 2.5f);
                            cm.o2(colorMatrix3, 0.75f);
                            i = 3;
                            vpaVar.f(3, colorMatrix3, 64);
                        } else {
                            i = 3;
                            vpaVar.f(3, null, v18.d4);
                        }
                        if (l2 == 0) {
                            l2 = i(i4);
                        }
                        vpaVar.i(i).c.a(l2);
                    }
                }
            }
            tL_starGiftUnique = null;
            if (tL_starGiftUnique != null) {
                z = true;
                this.w = z2;
                if (!z2) {
                }
                vpa vpaVar2 = this.c;
                vpaVar2.h(bitmap, kf8Var);
                vpaVar2.i(1).c.a(i3);
                vpaVar2.i(2).c.a(i3);
                if (this.v) {
                }
                if (this.w) {
                }
                if (l2 == 0) {
                }
                vpaVar2.i(i).c.a(l2);
            }
        }
        z = false;
        this.w = z2;
        if (!z2) {
        }
        vpa vpaVar22 = this.c;
        vpaVar22.h(bitmap, kf8Var);
        vpaVar22.i(1).c.a(i3);
        vpaVar22.i(2).c.a(i3);
        if (this.v) {
        }
        if (this.w) {
        }
        if (l2 == 0) {
        }
        vpaVar22.i(i).c.a(l2);
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        zw1 zw1Var = this.z;
        if (zw1Var.h != null) {
            return false;
        }
        if (z) {
            return (zw1Var.e != null || (user = zw1Var.f) == null || user.bot) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r8 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        if (android.text.TextUtils.equals(ki2.h(r15), ki2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(a54 a54Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        aw5 aw5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        aw5 aw5Var2;
        boolean equals;
        zw1 zw1Var = this.z;
        aw5Var = ((e) zw1Var).parentLayout;
        if (aw5Var == null || zw1Var.Ia != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        r7c r7cVar = a54Var != null ? a54Var.c : null;
        a54 a54Var2 = this.f;
        r7c r7cVar2 = a54Var2 != null ? a54Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (r7c.a(r7cVar2, r7cVar) && this.j == booleanValue) {
                iu3 iu3Var = ki2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(eb2.e(wallPaper.settings), eb2.e(wallPaper2.settings))) {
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
        i6c A0 = booleanValue ? j6c.J : j6c.A0();
        zv5 zv5Var = new zv5(A0, A0.c0, A0.o(), !z);
        a54 a54Var3 = this.f;
        if (a54Var3 == null && this.g == null) {
            Drawable q0 = j6c.q0();
            this.v = q0 instanceof rt7;
            p(q0);
            this.o = this.v ? -1 : j6c.v0(null, j6c.Tc, false);
            this.p = this.v ? -1 : j6c.v0(null, j6c.Uc, false);
            this.q = this.v ? -1 : j6c.v0(null, j6c.Uc, false);
            this.r = this.v ? -1 : j6c.v0(null, j6c.Vc, false);
        } else {
            if (this.v) {
                Drawable drawable = this.h;
                if (drawable instanceof rt7) {
                    Bitmap bitmap = ((rt7) drawable).h;
                    this.t = bitmap;
                    if (a54Var3 != null) {
                        TLRPC.ChatTheme chatTheme = a54Var3.d;
                        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                            TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                if (tL_starGiftUnique != null && this.j) {
                                    this.t = Bitmap.createBitmap(bitmap);
                                    new Canvas(this.t).drawColor(-870178270);
                                }
                            }
                        }
                        tL_starGiftUnique = null;
                        if (tL_starGiftUnique != null) {
                            this.t = Bitmap.createBitmap(bitmap);
                            new Canvas(this.t).drawColor(-870178270);
                        }
                    }
                }
            }
            Drawable drawable2 = this.h;
            if (drawable2 != null) {
                p(drawable2);
            }
        }
        this.s = this.u;
        this.o = this.v ? -1 : l(j6c.Tc, true);
        this.p = this.v ? -1 : l(j6c.Uc, true);
        this.q = this.v ? -1 : l(j6c.Uc, true);
        this.r = this.v ? -1 : l(j6c.Vc, true);
        if (a54Var != null || wallPaper != null) {
            int i = cm.q(this.h)[0];
            n();
            o();
        }
        zv5Var.f = false;
        if (zw1Var.o6 < 0) {
            zv5Var.g = false;
        }
        zv5Var.h = new gh((Object) this, (Object) a54Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            zv5Var.k = new uw1(this);
            zv5Var.i = new rw1(this, b2);
            zv5Var.j = new rw1(this, b);
        } else {
            if (zw1Var.p1 != null) {
                zw1Var.Rc();
            }
            zv5Var.h.run();
        }
        zv5Var.e = true;
        zv5Var.m = this;
        zv5Var.l = (short) 250;
        aw5Var2 = ((e) zw1Var).parentLayout;
        ((ActionBarLayout) aw5Var2).e(zv5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(a54 a54Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        h6c h6cVar;
        SparseIntArray R0;
        int indexOfKey2;
        i6c i6cVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        i6c O0;
        int i4;
        i6c O02;
        a54 a54Var2 = a54Var;
        zw1 zw1Var = this.z;
        if (zw1Var.Ia != null) {
            return;
        }
        this.f = a54Var2;
        this.g = wallPaper;
        Drawable backgroundImage = zw1Var.fragmentView != null ? zw1Var.p1.getBackgroundImage() : null;
        rt7 rt7Var = backgroundImage instanceof rt7 ? (rt7) backgroundImage : null;
        int i5 = rt7Var != null ? rt7Var.g : 0;
        if ((a54Var2 == null || a54Var2.a) && wallPaper == null && (indexOfKey = j6c.dm.indexOfKey(j6c.Wc)) >= 0) {
            j6c.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (a54Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable q0 = j6c.q0();
            if (q0 instanceof rt7) {
                ((rt7) q0).x(i5);
            }
            this.h = null;
            if (j6c.I.o() == this.j) {
                O02 = j6c.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (j6c.O0(string) != null && !j6c.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (j6c.O0(string2) != null && j6c.O0(string2).o()) {
                    str = string2;
                }
                O02 = this.j ? j6c.O0(str) : j6c.O0(str2);
            }
            j6c.q(O02, false, this.j);
            p(this.h);
            this.l = false;
            t();
            return;
        }
        this.l = false;
        if (a.b != null) {
            j6c.G(a.b, false);
        }
        if (a54Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.z).currentAccount;
            boolean z3 = this.j;
            ArrayList arrayList2 = a54Var2.f;
            i6c i6 = a54Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((z44) a54Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                z44 z44Var = (z44) ((lw5) a54Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = z44Var.b(i7);
                TLRPC.TL_theme tL_theme = ((z44) a54Var2.f.get(z3 ? 1 : 0)).b;
                i6c i6cVar2 = new i6c(j6c.O0(j6c.o0(b)));
                arrayList = arrayList2;
                h6cVar = i6cVar2.c(z44Var.a(), b, tL_theme, i, true);
                i6cVar2.u(h6cVar.a);
                i6 = i6cVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.e0;
                h6cVar = sparseArray != null ? (h6c) sparseArray.get(((z44) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                R0 = j6c.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                R0 = str3 != null ? j6c.R0(null, str3, strArr) : new SparseIntArray();
            }
            ((z44) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (h6cVar != null) {
                SparseIntArray clone = R0.clone();
                h6cVar.d(R0, clone);
                r7c r7cVar = a54Var2.c;
                if (r7cVar != null && !TextUtils.isEmpty(r7cVar.b) && (i6cVar = h6cVar.b) != null && i6cVar.b == null && !i6cVar.o()) {
                    h6c.g(clone);
                }
                R0 = clone;
            }
            SparseIntArray sparseIntArray = j6c.am;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (R0.indexOfKey(keyAt) < 0 && (indexOfKey2 = R0.indexOfKey(valueAt)) >= 0) {
                    R0.put(keyAt, R0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = j6c.Zl;
            for (int i9 = i2; i9 < iArr.length; i9++) {
                if (R0.indexOfKey(i9) < 0) {
                    R0.put(i9, iArr[i9]);
                }
            }
            this.d = R0;
        }
        if (!TextUtils.isEmpty(ki2.h(this.g))) {
            Drawable drawable2 = this.h;
            i4 = ((e) this.z).currentAccount;
            this.h = f29.e(drawable2, i4, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = eb2.d(this.h, wallPaper, this.j);
        } else {
            if (a54Var2.a) {
                i6c d = a54.d(this.j);
                i3 = ((e) this.z).currentAccount;
                j6c.F(d, a54Var2.g(i3, this.j ? 1 : 0), ((z44) a54Var2.f.get(this.j ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int i10 = i(j6c.ye);
                int i11 = i(j6c.ze);
                int i12 = i(j6c.Ae);
                int i13 = i(j6c.Be);
                rt7 rt7Var2 = new rt7();
                rt7Var2.v(a54Var2.j(this.j ? 1 : 0).settings.intensity, rt7Var2.t);
                TLRPC.Document e = a54Var2.e();
                if (rt7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    rt7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    rt7Var2.L.o0(rt7Var2.M);
                    if (rt7Var2.N) {
                        rt7Var2.L.H();
                    }
                }
                rt7Var2.L.c0(qy5.b(e), "80_80", null, null, null, 0);
                rt7Var2.L.M(1);
                rt7Var2.L.L(1);
                rt7Var2.i();
                rt7Var2.q(true, i10, i11, i12, i13);
                rt7Var2.x(i5);
                int f = rt7Var2.f();
                boolean z4 = this.j;
                g21 g21Var = new g21((Object) this, (Object) rt7Var2, (byte) 19);
                z44 z44Var2 = (z44) a54Var2.f.get(z4 ? 1 : 0);
                if (z44Var2 == null || z44Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h = a54Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = z44Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i14);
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
                    qy5 b2 = qy5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.c0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new o22((Object) g21Var, h, (byte) 4);
                    py5.z().J(imageReceiver2, null);
                }
                a54Var2 = a54Var;
                a54Var2.n(this.j ? 1 : 0, new tw1(this, a54Var2, z2, rt7Var2, f));
                drawable = rt7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (rt7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new sw1(rt7Var, (byte) 0));
                ofFloat.addListener(new vw1(rt7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof rt7) {
                rt7 rt7Var3 = (rt7) drawable3;
                rt7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new sw1(rt7Var3, (byte) 1));
                ofFloat2.addListener(new ww1(rt7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (a54Var2 != null || this.z.o6 < 0) {
            c = 0;
        } else {
            if (j6c.I.o() == this.j) {
                O0 = j6c.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (j6c.O0(string3) != null && !j6c.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (j6c.O0(string4) != null && j6c.O0(string4).o()) {
                    str = string4;
                }
                O0 = this.j ? j6c.O0(str) : j6c.O0(str2);
            }
            c = 0;
            j6c.q(O0, false, this.j);
        }
        int i17 = cm.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        zw1 zw1Var = this.z;
        if (zw1Var.Ia == null && this.f == null && this.g == null) {
            boolean z = zw1Var.X7() && !hwa.C0;
            if (z || this.l) {
                this.l = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        j6c.G(a.b, false);
                    }
                    n();
                    o();
                }
                p(j6c.q0());
                u(1.0f);
            }
        }
    }

    public final void u(float f) {
        int l;
        int l2;
        int l3;
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.u;
        boolean X7 = this.z.X7();
        int i2 = -1;
        if (this.v) {
            l = -1;
        } else {
            l = l(X7 ? j6c.za : j6c.Tc, true);
        }
        if (this.v) {
            l2 = -1;
        } else {
            l2 = l(X7 ? j6c.za : j6c.Uc, true);
        }
        if (this.v) {
            l3 = -1;
        } else {
            l3 = l(X7 ? j6c.Ba : j6c.Uc, true);
        }
        if (!this.v) {
            i2 = l(X7 ? j6c.Aa : j6c.Vc, true);
        }
        if (f != 1.0f) {
            i = lq2.f(f, this.s, i);
            l = lq2.f(f, this.o, l);
            l2 = lq2.f(f, this.p, l2);
            l3 = lq2.f(f, this.q, l3);
            i2 = lq2.f(f, this.r, i2);
        }
        boolean z = this.v;
        vpa vpaVar = this.c;
        if (!z) {
            vpaVar.i(1).c.a(i);
            vpaVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        j6c.A1(l, getDrawable("drawableMsgStickerCheck"));
        j6c.A1(l, getDrawable("drawableMsgStickerClock"));
        j6c.A1(l, getDrawable("drawableMsgStickerHalfCheck"));
        j6c.A1(l, getDrawable("drawableMsgStickerPinned"));
        j6c.A1(l, getDrawable("drawableMsgStickerReplies"));
        j6c.A1(l, getDrawable("drawableMsgStickerViews"));
        j6c.A1(i2, getDrawable("drawableBotInline"));
        j6c.A1(i2, getDrawable("drawableBotLink"));
        j6c.A1(i2, getDrawable("drawableBotLock"));
        j6c.A1(i2, getDrawable("drawable_botInvite"));
        j6c.A1(i2, getDrawable("drawableCommentSticker"));
        j6c.A1(i2, getDrawable("drawableGoIcon"));
        j6c.A1(i2, getDrawable("drawableReplyIcon"));
        j6c.A1(i2, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.t : null;
        vpaVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (vpaVar.h == bitmap2 && (bitmap2 == null || vpaVar.i == f)) {
            return;
        }
        vpaVar.h = bitmap2;
        vpaVar.i = f;
        vpaVar.j++;
    }

    @Override // f6c
    public final f6c h() {
        return this;
    }
}
