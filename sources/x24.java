// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x24 {
    public static final int[] h = {aje.la, aje.lb, aje.xi, aje.ye, aje.ze, aje.Ae, aje.Be, aje.Ce};
    public boolean a;
    public boolean b;
    public hke c;
    public uwb d;
    public String e;
    public final ArrayList f;
    public final int g;

    public x24(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new hke(str, null);
        this.d = lzh.a(str);
        w24 w24Var = new w24();
        w24Var.b = tL_theme;
        w24Var.d = 0;
        arrayList.add(w24Var);
        w24 w24Var2 = new w24();
        w24Var2.b = tL_theme;
        w24Var2.d = 1;
        arrayList.add(w24Var2);
    }

    public static x24 a(int i) {
        x24 x24Var = new x24(i);
        x24Var.e = "❌";
        x24Var.c = hke.d("❌");
        x24Var.d = lzh.a("❌");
        x24Var.b = true;
        w24 w24Var = new w24();
        w24Var.a = d(true);
        ArrayList arrayList = x24Var.f;
        arrayList.add(w24Var);
        w24 w24Var2 = new w24();
        w24Var2.a = d(false);
        arrayList.add(w24Var2);
        return x24Var;
    }

    public static x24 b(int i) {
        x24 x24Var = new x24(i);
        x24Var.e = "🏠";
        x24Var.c = hke.d("🏠");
        x24Var.d = lzh.a(x24Var.e);
        w24 w24Var = new w24();
        w24Var.a = aje.Q0("Blue");
        w24Var.e = 99;
        ArrayList arrayList = x24Var.f;
        arrayList.add(w24Var);
        w24 w24Var2 = new w24();
        w24Var2.a = aje.Q0("Day");
        w24Var2.e = 9;
        arrayList.add(w24Var2);
        w24 w24Var3 = new w24();
        w24Var3.a = aje.Q0("Night");
        w24Var3.e = 0;
        arrayList.add(w24Var3);
        w24 w24Var4 = new w24();
        w24Var4.a = aje.Q0("Dark Blue");
        w24Var4.e = 0;
        arrayList.add(w24Var4);
        return x24Var;
    }

    public static x24 c(int i, TLRPC.TL_theme tL_theme) {
        x24 x24Var = new x24(i);
        String str = tL_theme.emoticon;
        x24Var.e = str;
        x24Var.c = new hke(str, null);
        x24Var.d = lzh.a(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            w24 w24Var = new w24();
            w24Var.b = tL_theme;
            w24Var.d = i2;
            x24Var.f.add(w24Var);
        }
        return x24Var;
    }

    public static zie d(boolean z) {
        zie B0 = z ? aje.J : aje.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = aje.Q0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = aje.Q0(z ? "Dark Blue" : "Blue");
            }
        }
        return new zie(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return aje.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        return aje.D0(i);
    }

    public static void p(int i, long j, s1d s1dVar, d8f d8fVar) {
        if (s1dVar.pattern) {
            nm.h3(new mn3(i, ctf.b(s1dVar), !TextUtils.isEmpty(s1dVar.slug), s1dVar, new z72(d8fVar, (byte) 1)));
        } else {
            sg2.e(i);
            sg2.s.b(new tu(j, (Object) new hv0(i, j, s1dVar, d8fVar), (byte) 9));
        }
    }

    public static void r(zie zieVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        yie yieVar;
        if (zieVar != null) {
            if (i < 0 || (sparseArray = zieVar.e0) == null || !((yieVar = (yie) sparseArray.get(i)) == null || yieVar.z)) {
                if (zieVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (zieVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (zieVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (zieVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (zieVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, zieVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        uwb uwbVar = this.d;
        if (uwbVar instanceof wwb) {
            return goe.e(((wwb) uwbVar).gift);
        }
        if (uwbVar instanceof vwb) {
            return sy6.e0(this.g).W(((vwb) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        yie yieVar;
        SparseIntArray T0;
        int indexOfKey;
        zie zieVar;
        yie yieVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((w24) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        zie j = j(i2);
        if (j == null) {
            int i3 = ((w24) arrayList.get(i2)).d;
            ur5 ur5Var = (ur5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((w24) arrayList.get(i2)).b;
            zie Q0 = ur5Var != null ? aje.Q0(aje.p0(((w24) ur5Var).b(i3))) : aje.Q0("Blue");
            if (Q0 != null) {
                zie zieVar2 = new zie(Q0);
                if (ur5Var != null) {
                    w24 w24Var = (w24) ur5Var;
                    yieVar2 = zieVar2.c(w24Var.a(), w24Var.b(i3), tL_theme, i, true);
                } else {
                    yieVar2 = null;
                }
                if (yieVar2 != null) {
                    zieVar2.u(yieVar2.a);
                }
                yieVar = yieVar2;
                j = zieVar2;
            }
            yieVar = null;
        } else {
            SparseArray sparseArray = j.e0;
            if (sparseArray != null) {
                yieVar = (yie) sparseArray.get(((w24) arrayList.get(i2)).e);
            }
            yieVar = null;
        }
        if (j == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (j.b != null) {
            T0 = aje.T0(new File(j.b), null, strArr);
        } else {
            String str = j.d;
            T0 = str != null ? aje.T0(null, str, strArr) : new SparseIntArray();
        }
        int i4 = 0;
        ((w24) arrayList.get(i2)).g = strArr[0];
        if (yieVar != null) {
            SparseIntArray clone = T0.clone();
            yieVar.d(T0, clone);
            hke hkeVar = this.c;
            if (hkeVar != null && !TextUtils.isEmpty(hkeVar.b) && (zieVar = yieVar.b) != null && zieVar.b == null && !zieVar.o()) {
                yie.g(clone);
            }
            T0 = clone;
        }
        SparseIntArray sparseIntArray2 = aje.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((w24) arrayList.get(i2)).f = sparseIntArray3;
        while (true) {
            try {
                int[] iArr = h;
                if (i4 >= iArr.length) {
                    return sparseIntArray3;
                }
                int i5 = iArr[i4];
                int indexOfKey2 = T0.indexOfKey(i5);
                if (indexOfKey2 >= 0) {
                    sparseIntArray3.put(i5, T0.valueAt(indexOfKey2));
                } else {
                    int i6 = sparseIntArray2.get(i5, -1);
                    if (i6 >= 0 && (indexOfKey = T0.indexOfKey(i6)) >= 0) {
                        sparseIntArray3.put(i5, T0.valueAt(indexOfKey));
                    }
                }
                i4++;
            } catch (Exception e) {
                tg4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final TL_stars.TL_starGiftUnique h() {
        uwb uwbVar = this.d;
        if (!(uwbVar instanceof wwb)) {
            return null;
        }
        TL_stars.StarGift starGift = ((wwb) uwbVar).gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) starGift;
        }
        return null;
    }

    public final long i(int i) {
        return ((w24) this.f.get(i)).a();
    }

    public final zie j(int i) {
        return ((w24) this.f.get(i)).a;
    }

    public final s1d k(int i) {
        w24 w24Var = (w24) this.f.get(i);
        hsc b = w24Var.b(w24Var.d);
        if (b != null) {
            return b.wallpaper;
        }
        return null;
    }

    public final void l() {
        g(0, 0);
        g(0, 1);
    }

    public final boolean m() {
        return this.a || this.b;
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i2) != null) {
                SparseIntArray g = g(i, i2);
                ((w24) arrayList.get(i2)).h = f(g, aje.la);
                ((w24) arrayList.get(i2)).i = f(g, aje.lb);
                ((w24) arrayList.get(i2)).j = f(g, aje.xi);
                ((w24) arrayList.get(i2)).k = g.get(aje.ye, 0);
                ((w24) arrayList.get(i2)).l = g.get(aje.ze, 0);
                ((w24) arrayList.get(i2)).m = g.get(aje.Ae, 0);
                ((w24) arrayList.get(i2)).n = g.get(aje.Be, 0);
                w24 w24Var = (w24) arrayList.get(i2);
                g.get(aje.Ce, 0);
                w24Var.getClass();
                if (((w24) arrayList.get(i2)).a != null && ((w24) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((w24) arrayList.get(i2)).e >= 0 ? ((w24) arrayList.get(i2)).e : ((w24) arrayList.get(i2)).a.c0) == 99) {
                        ((w24) arrayList.get(i2)).k = -2368069;
                        ((w24) arrayList.get(i2)).l = -9722489;
                        ((w24) arrayList.get(i2)).m = -2762611;
                        ((w24) arrayList.get(i2)).n = -7817084;
                    }
                }
            }
            i2++;
        }
    }

    public final void o(int i, ResultCallback resultCallback) {
        s1d k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
            }
        } else {
            long i2 = i(i);
            p(this.g, k.id, k, new v24(resultCallback, i2, (byte) 0));
        }
    }

    public final void q(int i, ResultCallback resultCallback) {
        s1d k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long i2 = i(i);
        if (i2 == 0) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        Bitmap bitmap = (Bitmap) sg2.e(this.g).a.get(Long.valueOf(i2));
        if (bitmap == null) {
            bitmap = n2i.b("thumb_" + i2);
        }
        if (bitmap != null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), bitmap));
                return;
            }
            return;
        }
        TLRPC.Document document = k.document;
        if (document == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), null));
            }
        } else {
            yt5 c = yt5.c(og4.y(document.thumbs, yv7.V1, false, null, false), k.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.C1 = false;
            imageReceiver.b0(c, "120_140", null, null, null, 1);
            imageReceiver.k1 = new j12((Object) resultCallback, i2, (byte) 5);
            xt5.z().J(imageReceiver, null);
        }
    }

    public x24(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public x24(int i, wwb wwbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = wwbVar.gift.slug;
        this.c = hke.c(wwbVar);
        this.d = wwbVar;
        w24 w24Var = new w24();
        w24Var.c = wwbVar;
        w24Var.d = 0;
        arrayList.add(w24Var);
        w24 w24Var2 = new w24();
        w24Var2.c = wwbVar;
        w24Var2.d = 1;
        arrayList.add(w24Var2);
    }
}
