// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vx8 extends ij2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public ne0 g;
    public final /* synthetic */ wx8 h;

    public vx8(wx8 wx8Var, Context context, av8 av8Var) {
        this.h = wx8Var;
        this.e = context;
        this.g = av8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // cz7
    public final void a(hnc hncVar, Object obj) {
        tx8 tx8Var = (tx8) obj;
        View view = tx8Var.b;
        if (view != null) {
            hncVar.removeView(view);
        }
        if (tx8Var.a) {
            return;
        }
        rx8 rx8Var = tx8Var.c;
        if (rx8Var.getImageReceiver().n0 != null) {
            Drawable t = rx8Var.getImageReceiver().t();
            if (t instanceof km) {
                ((km) t).w(rx8Var);
            }
        }
        rx8Var.setRoundRadius(0);
        hncVar.removeView(rx8Var);
        rx8Var.getImageReceiver().c();
    }

    @Override // cz7
    public final int b() {
        return this.c.size();
    }

    @Override // cz7
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((tx8) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // cz7
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ac  */
    @Override // cz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(hnc hncVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        tx8 tx8Var = (tx8) this.c.get(i);
        int k = k(i);
        wx8 wx8Var = this.h;
        boolean z3 = wx8Var.j1;
        SparseArray sparseArray2 = wx8Var.e1;
        ArrayList arrayList = wx8Var.c1;
        ArrayList arrayList2 = wx8Var.b1;
        ArrayList arrayList3 = wx8Var.Y0;
        ArrayList arrayList4 = wx8Var.Z0;
        ArrayList arrayList5 = wx8Var.a1;
        ArrayList arrayList6 = wx8Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            tx8Var.a = true;
            ux8 ux8Var = tx8Var.b;
            if (ux8Var == null) {
                ux8Var = new ux8(context);
                tx8Var.b = ux8Var;
            }
            if (ux8Var.getParent() == null) {
                hncVar.addView(tx8Var.b);
            }
            return tx8Var;
        }
        tx8Var.a = false;
        ux8 ux8Var2 = tx8Var.b;
        if (ux8Var2 != null && ux8Var2.getParent() != null) {
            hncVar.removeView(tx8Var.b);
        }
        if (tx8Var.c == null) {
            rx8 rx8Var = new rx8(wx8Var, context, i, this.f);
            tx8Var.c = rx8Var;
            this.d.set(i, rx8Var);
        }
        if (tx8Var.c.getParent() == null) {
            hncVar.addView(tx8Var.c);
        }
        tx8Var.c.getImageReceiver().x0 = true;
        int i3 = wx8Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                jq5 jq5Var = (jq5) arrayList6.get(i3);
                tx8Var.c.M = jq5Var != null;
                z = arrayList5.get(i3) == null;
                jq5 jq5Var2 = (jq5) arrayList4.get(i3);
                String str2 = (jq5Var2 == null || !(jq5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + wx8Var.F0;
                rx8 rx8Var2 = tx8Var.c;
                mic micVar = (mic) arrayList5.get(i3);
                jq5 jq5Var3 = (jq5) arrayList3.get(i3);
                jq5 jq5Var4 = (jq5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = rx8Var2.a;
                if (micVar != null) {
                    imageReceiver.g0(micVar);
                } else {
                    imageReceiver.Y(jq5Var, null, jq5Var3, null, jq5Var4, str2, null, intValue, null, str3, 1);
                }
                rx8Var2.f();
                if (i3 >= 0) {
                }
                if (z) {
                }
                tx8Var.c.getImageReceiver().h1 = new qu8(this, (byte) 1);
                tx8Var.c.getImageReceiver().l1 = (byte) 2;
                rx8 rx8Var3 = tx8Var.c;
                int i4 = wx8Var.n1;
                int i5 = wx8Var.o1;
                rx8Var3.t(i4, i4, i5, i5);
                tx8Var.c.setTag(Integer.valueOf(i2));
                return tx8Var;
            }
            z = false;
            if (i3 >= 0) {
            }
            if (z) {
            }
            tx8Var.c.getImageReceiver().h1 = new qu8(this, (byte) 1);
            tx8Var.c.getImageReceiver().l1 = (byte) 2;
            rx8 rx8Var32 = tx8Var.c;
            int i42 = wx8Var.n1;
            int i52 = wx8Var.o1;
            rx8Var32.t(i42, i42, i52, i52);
            tx8Var.c.setTag(Integer.valueOf(i2));
            return tx8Var;
        }
        ne0 ne0Var = this.g;
        Drawable t = ne0Var == null ? null : ne0Var.getImageReceiver().t();
        if (t instanceof km) {
            km kmVar = (km) t;
            if (kmVar.s()) {
                tx8Var.c.setImageDrawable(t);
                kmVar.f(tx8Var.c);
                kmVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if (i3 >= 0 && i3 < arrayList.size() && arrayList.get(i3) != null) {
                    z = true;
                }
                if (z) {
                    SparseArray sparseArray3 = sparseArray;
                    tx8Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    rx8 rx8Var4 = tx8Var.c;
                    if (rx8Var4.I == null) {
                        rx8Var4.I = new RadialProgress2(rx8Var4, null);
                        RadialProgress2 radialProgress2 = tx8Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        tx8Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, tx8Var.c.I);
                    }
                    if (wx8Var.h1) {
                        wx8Var.invalidate();
                    } else {
                        wx8Var.postInvalidateOnAnimation();
                    }
                }
                tx8Var.c.getImageReceiver().h1 = new qu8(this, (byte) 1);
                tx8Var.c.getImageReceiver().l1 = (byte) 2;
                rx8 rx8Var322 = tx8Var.c;
                int i422 = wx8Var.n1;
                int i522 = wx8Var.o1;
                rx8Var322.t(i422, i422, i522, i522);
                tx8Var.c.setTag(Integer.valueOf(i2));
                return tx8Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            jq5 jq5Var5 = (jq5) arrayList6.get(i3);
            tx8Var.c.M = jq5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!wx8Var.K0 || jq5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (jq5Var5.p == 2) {
                    str = "avatar";
                    jq5 jq5Var6 = (jq5) arrayList4.get(i3);
                    ne0 ne0Var2 = this.g;
                    i2 = k;
                    n = (ne0Var2 == null && wx8Var.f1) ? ne0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(wx8Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        rx8 rx8Var5 = tx8Var.c;
                        jq5 jq5Var7 = (jq5) arrayList6.get(i3);
                        jq5 jq5Var8 = (jq5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        rx8Var5.getClass();
                        rx8Var5.a.Y(jq5Var7, str, jq5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        rx8Var5.f();
                    } else if (wx8Var.L0 == null) {
                        rx8 rx8Var6 = tx8Var.c;
                        mic micVar2 = (mic) arrayList5.get(i3);
                        jq5 jq5Var9 = (jq5) arrayList6.get(i3);
                        jq5 jq5Var10 = (jq5) arrayList3.get(i3);
                        jq5 jq5Var11 = wx8Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = rx8Var6.a;
                        if (micVar2 != null) {
                            imageReceiver2.g0(micVar2);
                        } else {
                            imageReceiver2.Y(jq5Var9, str, jq5Var10, null, jq5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        rx8Var6.f();
                    } else {
                        String str4 = (jq5Var6 == null || !(jq5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        rx8 rx8Var7 = tx8Var.c;
                        mic micVar3 = (mic) arrayList5.get(i3);
                        jq5 jq5Var12 = (jq5) arrayList3.get(i3);
                        jq5 jq5Var13 = (jq5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = rx8Var7.a;
                        if (micVar3 != null) {
                            imageReceiver3.g0(micVar3);
                        } else {
                            imageReceiver3.Y(jq5Var5, null, jq5Var12, null, jq5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        rx8Var7.f();
                    }
                    z = z2;
                    if (i3 >= 0) {
                        z = true;
                    }
                    if (z) {
                    }
                    tx8Var.c.getImageReceiver().h1 = new qu8(this, (byte) 1);
                    tx8Var.c.getImageReceiver().l1 = (byte) 2;
                    rx8 rx8Var3222 = tx8Var.c;
                    int i4222 = wx8Var.n1;
                    int i5222 = wx8Var.o1;
                    rx8Var3222.t(i4222, i4222, i5222, i5222);
                    tx8Var.c.setTag(Integer.valueOf(i2));
                    return tx8Var;
                }
            }
            str = null;
            jq5 jq5Var62 = (jq5) arrayList4.get(i3);
            ne0 ne0Var22 = this.g;
            i2 = k;
            if (ne0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(wx8Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (wx8Var.L0 == null) {
            }
            z = z2;
            if (i3 >= 0) {
            }
            if (z) {
            }
            tx8Var.c.getImageReceiver().h1 = new qu8(this, (byte) 1);
            tx8Var.c.getImageReceiver().l1 = (byte) 2;
            rx8 rx8Var32222 = tx8Var.c;
            int i42222 = wx8Var.n1;
            int i52222 = wx8Var.o1;
            rx8Var32222.t(i42222, i42222, i52222, i52222);
            tx8Var.c.setTag(Integer.valueOf(i2));
            return tx8Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if (i3 >= 0) {
        }
        if (z) {
        }
        tx8Var.c.getImageReceiver().h1 = new qu8(this, (byte) 1);
        tx8Var.c.getImageReceiver().l1 = (byte) 2;
        rx8 rx8Var322222 = tx8Var.c;
        int i422222 = wx8Var.n1;
        int i522222 = wx8Var.o1;
        rx8Var322222.t(i422222, i422222, i522222, i522222);
        tx8Var.c.setTag(Integer.valueOf(i2));
        return tx8Var;
    }

    @Override // cz7
    public final boolean f(View view, Object obj) {
        tx8 tx8Var = (tx8) obj;
        return tx8Var.a ? view == tx8Var.b : view == tx8Var.c;
    }

    @Override // cz7
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((ne0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        wx8 wx8Var = this.h;
        int size = wx8Var.Y0.size();
        if (wx8Var.j1) {
            size++;
        }
        of7 of7Var = wx8Var.T0;
        int max = Math.max(of7Var == null ? 0 : of7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new tx8());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // ij2
    public final int j() {
        wx8 wx8Var = this.h;
        int size = wx8Var.Y0.size();
        if (wx8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return wx8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
