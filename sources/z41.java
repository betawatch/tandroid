// default package

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z41 implements w87, lrd {
    public static final e31 f = new e31();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z41(hw7 hw7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        vk6 vk6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = hw7Var;
        Context context = hw7Var.a;
        ArrayList arrayList3 = hw7Var.G;
        ArrayList arrayList4 = hw7Var.c;
        ArrayList arrayList5 = hw7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = bx5.a(context, hw7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = hw7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(hw7Var.e).setContentText(hw7Var.f).setContentInfo(null).setContentIntent(hw7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(hw7Var.i).setProgress(hw7Var.n, hw7Var.o, hw7Var.p);
        IconCompat iconCompat = hw7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : x0f.a(iconCompat, context));
        builder.setSubText(hw7Var.m).setUsesChronometer(false).setPriority(hw7Var.j);
        ArrayList arrayList6 = hw7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            wv7 wv7Var = (wv7) obj;
            IconCompat a = wv7Var.a();
            byte b = wv7Var.f;
            boolean z = wv7Var.d;
            Bundle bundle = wv7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? x0f.a(a, context2) : context2, wv7Var.h, wv7Var.i);
            vi9[] vi9VarArr = wv7Var.c;
            if (vi9VarArr != null) {
                RemoteInput[] a2 = vi9.a(vi9VarArr);
                int length = a2.length;
                int i6 = 0;
                while (i6 < length) {
                    RemoteInput[] remoteInputArr = a2;
                    builder2.addRemoteInput(remoteInputArr[i6]);
                    i6++;
                    a2 = remoteInputArr;
                }
            }
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 24) {
                ui0.m(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                gp.A(builder2, b);
            }
            if (i7 >= 29) {
                td.s(builder2);
            }
            if (i7 >= 31) {
                fz.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", wv7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = hw7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(hw7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(hw7Var.t);
        ((Notification.Builder) this.c).setGroup(hw7Var.q);
        ((Notification.Builder) this.c).setSortKey(hw7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(hw7Var.r);
        this.a = hw7Var.C;
        ((Notification.Builder) this.c).setCategory(hw7Var.u);
        ((Notification.Builder) this.c).setColor(hw7Var.w);
        ((Notification.Builder) this.c).setVisibility(hw7Var.x);
        ((Notification.Builder) this.c).setPublicVersion(null);
        ((Notification.Builder) this.c).setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList4 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList4.size());
                int size2 = arrayList4.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj2 = arrayList4.get(i8);
                    i8++;
                    uf8 uf8Var = (uf8) obj2;
                    CharSequence charSequence = uf8Var.a;
                    String str2 = uf8Var.c;
                    if (str2 == null) {
                        if (charSequence != null) {
                            str2 = "name:" + ((Object) charSequence);
                        } else {
                            str2 = "";
                        }
                    }
                    arrayList2.add(str2);
                }
            }
            if (arrayList2 != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList2;
                } else {
                    rt rtVar = new rt(arrayList3.size() + arrayList2.size());
                    rtVar.addAll(arrayList2);
                    rtVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(rtVar);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList3.get(i9);
                i9++;
                ((Notification.Builder) this.c).addPerson((String) obj3);
            }
        }
        if (arrayList5.size() > 0) {
            Bundle bundle4 = hw7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                hw7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                wv7 wv7Var2 = (wv7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = wv7Var2.a();
                Bundle bundle9 = wv7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", wv7Var2.h);
                bundle8.putParcelable("actionIntent", wv7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, wv7Var2.d);
                bundle8.putBundle("extras", bundle10);
                vi9[] vi9VarArr2 = wv7Var2.c;
                if (vi9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[vi9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < vi9VarArr2.length) {
                        vi9 vi9Var = vi9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        vi9Var.getClass();
                        vi9[] vi9VarArr3 = vi9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", vi9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", vi9Var.b);
                        HashSet hashSet = vi9Var.c;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList8 = new ArrayList<>(hashSet.size());
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                arrayList8.add((String) it.next());
                            }
                            bundle11.putStringArrayList("allowedDataTypes", arrayList8);
                        }
                        bundleArr[i12] = bundle11;
                        i11 = i12 + 1;
                        vi9VarArr2 = vi9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", wv7Var2.e);
                bundle8.putInt("semanticAction", wv7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = hw7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                hw7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(hw7Var.v);
            ui0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            bx5.h((Notification.Builder) this.c);
            bx5.j((Notification.Builder) this.c);
            bx5.k((Notification.Builder) this.c, hw7Var.z);
            bx5.l((Notification.Builder) this.c, hw7Var.B);
            bx5.i((Notification.Builder) this.c, hw7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(hw7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        uf8 uf8Var2 = (uf8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        uf8Var2.getClass();
                        gp.a(builder3, gp.G(uf8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                td.p((Notification.Builder) this.c, hw7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                fw7 fw7Var = hw7Var.E;
                if (fw7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = ew7.a(fw7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = dw7.a(fw7Var);
                    }
                    td.r(builder4, bubbleMetadata2);
                    vk6Var = hw7Var.A;
                    if (vk6Var == null) {
                        td.v((Notification.Builder) this.c, vk6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                td.r(builder4, bubbleMetadata2);
                vk6Var = hw7Var.A;
                if (vk6Var == null) {
                }
            }
        }
        i = 0;
        bubbleMetadata = null;
        if (i13 >= 28) {
        }
        i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
        }
    }

    public static void m(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // w87
    public final boolean a() {
        return true;
    }

    @Override // w87
    public final void b(nva nvaVar, t7 t7Var) {
        this.a = nvaVar != null;
    }

    @Override // w87
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // lrd
    public final ArrayList d(vw5 vw5Var) {
        Bitmap createBitmap;
        if (((y2e) this.e) == null) {
            zzb();
        }
        if (((y2e) this.e) == null) {
            throw new dn7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = vw5Var.a;
        n7f.h(bitmap);
        int i = vw5Var.d;
        int i2 = vw5Var.b;
        int i3 = vw5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            y2e y2eVar = (y2e) this.e;
            n7f.h(y2eVar);
            kz7 kz7Var = new kz7(createBitmap);
            Parcel R = y2eVar.R();
            int i4 = qwd.a;
            R.writeStrongBinder(kz7Var);
            R.writeInt(1);
            int r = q9f.r(R, 20293);
            q9f.q(R, 2, 4);
            R.writeInt(-1);
            q9f.s(R, r);
            Parcel T = y2eVar.T(R, 1);
            xre[] xreVarArr = (xre[]) T.createTypedArray(xre.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (xre xreVar : xreVarArr) {
                arrayList.add(new us5(xreVar.c, xreVar.d, xreVar.b, xreVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new dn7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // w87
    public final boolean e() {
        return false;
    }

    @Override // w87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // w87
    public final boolean g() {
        return true;
    }

    @Override // w87
    public final int getButtonsGlassBackgroundColor() {
        xm0 xm0Var = (xm0) ((k15) this.d).b;
        return xm0Var.a(xm0Var.e);
    }

    @Override // w87
    public final jm0 getButtonsGlassColorProvider() {
        return (k15) this.d;
    }

    @Override // w87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // w87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // w87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // w87
    public final jm0 getMenuGlassColorProvider() {
        return (k15) this.d;
    }

    @Override // w87
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // w87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // w87
    public final cyb getMenuResourcesProvider() {
        return ((l15) this.e).d;
    }

    @Override // w87
    public final int getMenuRise() {
        return 0;
    }

    @Override // w87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // w87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // w87
    public final View getMenuView() {
        return null;
    }

    @Override // w87
    public final nva getOpenMenuOverlay() {
        if (this.a) {
            return (nva) this.c;
        }
        return null;
    }

    @Override // w87
    public final boolean h() {
        return true;
    }

    @Override // w87
    public final boolean i() {
        return false;
    }

    @Override // w87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // w87
    public final rm0 k(nva nvaVar) {
        rm0 c = ((l15) this.e).c.e.c(nvaVar, null, false);
        c.q((k15) this.d);
        ft8.s(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override // w87
    public final boolean l() {
        return false;
    }

    @Override // w87
    public final void setMenuGlassFrostedProgress(float f2) {
        m55 m55Var = ((l15) this.e).c.f;
        if (m55Var != null) {
            m55Var.j(f2);
        }
        ((k15) this.d).a = f2;
    }

    @Override // lrd
    public final void zzb() {
        tle b9eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((y2e) this.e) == null) {
            try {
                IBinder b = wv3.c(context, wv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = jee.b;
                if (b == null) {
                    b9eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    b9eVar = queryLocalInterface instanceof tle ? (tle) queryLocalInterface : new b9e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                y2e Z = ((b9e) b9eVar).Z(new kz7(context), (k2f) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                q28.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new dn7("Failed to create legacy image labeler.", e);
            } catch (tv3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new dn7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                q28.a(context);
                this.a = true;
            }
        }
    }

    @Override // lrd
    public final void zzc() {
        y2e y2eVar = (y2e) this.e;
        if (y2eVar != null) {
            try {
                y2eVar.V(y2eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, xs5 xs5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new k2f(1, -1, xs5Var.a, 1);
        h65.b.getClass();
        this.d = a75.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(cb4 cb4Var, is4 is4Var, g3c g3cVar, ytf ytfVar, boolean z) {
        this.b = cb4Var;
        this.c = is4Var;
        this.d = g3cVar;
        this.e = ytfVar;
        this.a = z;
    }

    public z41(l15 l15Var, LinearLayout linearLayout, nva nvaVar) {
        this.e = l15Var;
        this.d = new k15(u4e.l(l15Var.d));
        this.b = linearLayout;
        this.c = nvaVar;
    }
}
