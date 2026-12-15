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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z41 implements u87, jrd {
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
    public z41(fw7 fw7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        tk6 tk6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = fw7Var;
        Context context = fw7Var.a;
        ArrayList arrayList3 = fw7Var.G;
        ArrayList arrayList4 = fw7Var.c;
        ArrayList arrayList5 = fw7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = zw5.a(context, fw7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = fw7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(fw7Var.e).setContentText(fw7Var.f).setContentInfo(null).setContentIntent(fw7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(fw7Var.i).setProgress(fw7Var.n, fw7Var.o, fw7Var.p);
        IconCompat iconCompat = fw7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : v0f.a(iconCompat, context));
        builder.setSubText(fw7Var.m).setUsesChronometer(false).setPriority(fw7Var.j);
        ArrayList arrayList6 = fw7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            uv7 uv7Var = (uv7) obj;
            IconCompat a = uv7Var.a();
            byte b = uv7Var.f;
            boolean z = uv7Var.d;
            Bundle bundle = uv7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? v0f.a(a, context2) : context2, uv7Var.h, uv7Var.i);
            ti9[] ti9VarArr = uv7Var.c;
            if (ti9VarArr != null) {
                RemoteInput[] a2 = ti9.a(ti9VarArr);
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
            bundle2.putBoolean("android.support.action.showsUserInterface", uv7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = fw7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(fw7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(fw7Var.t);
        ((Notification.Builder) this.c).setGroup(fw7Var.q);
        ((Notification.Builder) this.c).setSortKey(fw7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(fw7Var.r);
        this.a = fw7Var.C;
        ((Notification.Builder) this.c).setCategory(fw7Var.u);
        ((Notification.Builder) this.c).setColor(fw7Var.w);
        ((Notification.Builder) this.c).setVisibility(fw7Var.x);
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
                    sf8 sf8Var = (sf8) obj2;
                    CharSequence charSequence = sf8Var.a;
                    String str2 = sf8Var.c;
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
            Bundle bundle4 = fw7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                fw7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                uv7 uv7Var2 = (uv7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = uv7Var2.a();
                Bundle bundle9 = uv7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", uv7Var2.h);
                bundle8.putParcelable("actionIntent", uv7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, uv7Var2.d);
                bundle8.putBundle("extras", bundle10);
                ti9[] ti9VarArr2 = uv7Var2.c;
                if (ti9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[ti9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < ti9VarArr2.length) {
                        ti9 ti9Var = ti9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        ti9Var.getClass();
                        ti9[] ti9VarArr3 = ti9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", ti9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", ti9Var.b);
                        HashSet hashSet = ti9Var.c;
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
                        ti9VarArr2 = ti9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", uv7Var2.e);
                bundle8.putInt("semanticAction", uv7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = fw7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                fw7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(fw7Var.v);
            ui0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            zw5.h((Notification.Builder) this.c);
            zw5.j((Notification.Builder) this.c);
            zw5.k((Notification.Builder) this.c, fw7Var.z);
            zw5.l((Notification.Builder) this.c, fw7Var.B);
            zw5.i((Notification.Builder) this.c, fw7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(fw7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        sf8 sf8Var2 = (sf8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        sf8Var2.getClass();
                        gp.a(builder3, gp.G(sf8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                td.p((Notification.Builder) this.c, fw7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                dw7 dw7Var = fw7Var.E;
                if (dw7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = cw7.a(dw7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = bw7.a(dw7Var);
                    }
                    td.r(builder4, bubbleMetadata2);
                    tk6Var = fw7Var.A;
                    if (tk6Var == null) {
                        td.v((Notification.Builder) this.c, tk6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                td.r(builder4, bubbleMetadata2);
                tk6Var = fw7Var.A;
                if (tk6Var == null) {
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

    @Override // u87
    public final boolean a() {
        return true;
    }

    @Override // u87
    public final void b(lva lvaVar, t7 t7Var) {
        this.a = lvaVar != null;
    }

    @Override // u87
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // jrd
    public final ArrayList d(tw5 tw5Var) {
        Bitmap createBitmap;
        if (((w2e) this.e) == null) {
            zzb();
        }
        if (((w2e) this.e) == null) {
            throw new bn7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = tw5Var.a;
        l7f.h(bitmap);
        int i = tw5Var.d;
        int i2 = tw5Var.b;
        int i3 = tw5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            w2e w2eVar = (w2e) this.e;
            l7f.h(w2eVar);
            iz7 iz7Var = new iz7(createBitmap);
            Parcel R = w2eVar.R();
            int i4 = owd.a;
            R.writeStrongBinder(iz7Var);
            R.writeInt(1);
            int r = o9f.r(R, 20293);
            o9f.q(R, 2, 4);
            R.writeInt(-1);
            o9f.s(R, r);
            Parcel T = w2eVar.T(R, 1);
            vre[] vreVarArr = (vre[]) T.createTypedArray(vre.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (vre vreVar : vreVarArr) {
                arrayList.add(new ss5(vreVar.c, vreVar.d, vreVar.b, vreVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new bn7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // u87
    public final boolean e() {
        return false;
    }

    @Override // u87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // u87
    public final boolean g() {
        return true;
    }

    @Override // u87
    public final int getButtonsGlassBackgroundColor() {
        xm0 xm0Var = (xm0) ((i15) this.d).b;
        return xm0Var.a(xm0Var.e);
    }

    @Override // u87
    public final jm0 getButtonsGlassColorProvider() {
        return (i15) this.d;
    }

    @Override // u87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // u87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // u87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // u87
    public final jm0 getMenuGlassColorProvider() {
        return (i15) this.d;
    }

    @Override // u87
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // u87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // u87
    public final ayb getMenuResourcesProvider() {
        return ((j15) this.e).d;
    }

    @Override // u87
    public final int getMenuRise() {
        return 0;
    }

    @Override // u87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // u87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // u87
    public final View getMenuView() {
        return null;
    }

    @Override // u87
    public final lva getOpenMenuOverlay() {
        if (this.a) {
            return (lva) this.c;
        }
        return null;
    }

    @Override // u87
    public final boolean h() {
        return true;
    }

    @Override // u87
    public final boolean i() {
        return false;
    }

    @Override // u87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // u87
    public final rm0 k(lva lvaVar) {
        rm0 c = ((j15) this.e).c.e.c(lvaVar, null, false);
        c.q((i15) this.d);
        dt8.s(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override // u87
    public final boolean l() {
        return false;
    }

    @Override // u87
    public final void setMenuGlassFrostedProgress(float f2) {
        k55 k55Var = ((j15) this.e).c.f;
        if (k55Var != null) {
            k55Var.j(f2);
        }
        ((i15) this.d).a = f2;
    }

    @Override // jrd
    public final void zzb() {
        rle z8eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((w2e) this.e) == null) {
            try {
                IBinder b = wv3.c(context, wv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = hee.b;
                if (b == null) {
                    z8eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    z8eVar = queryLocalInterface instanceof rle ? (rle) queryLocalInterface : new z8e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                w2e Z = ((z8e) z8eVar).Z(new iz7(context), (i2f) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                n28.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new bn7("Failed to create legacy image labeler.", e);
            } catch (tv3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new bn7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                n28.a(context);
                this.a = true;
            }
        }
    }

    @Override // jrd
    public final void zzc() {
        w2e w2eVar = (w2e) this.e;
        if (w2eVar != null) {
            try {
                w2eVar.V(w2eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, vs5 vs5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new i2f(1, -1, vs5Var.a, 1);
        f65.b.getClass();
        this.d = y65.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(cb4 cb4Var, is4 is4Var, e3c e3cVar, wtf wtfVar, boolean z) {
        this.b = cb4Var;
        this.c = is4Var;
        this.d = e3cVar;
        this.e = wtfVar;
        this.a = z;
    }

    public z41(j15 j15Var, LinearLayout linearLayout, lva lvaVar) {
        this.e = j15Var;
        this.d = new i15(s4e.l(j15Var.d));
        this.b = linearLayout;
        this.c = lvaVar;
    }
}
