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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z41 implements t87, hrd {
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
    public z41(ew7 ew7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        sk6 sk6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = ew7Var;
        Context context = ew7Var.a;
        ArrayList arrayList3 = ew7Var.G;
        ArrayList arrayList4 = ew7Var.c;
        ArrayList arrayList5 = ew7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = yw5.a(context, ew7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = ew7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(ew7Var.e).setContentText(ew7Var.f).setContentInfo(null).setContentIntent(ew7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(ew7Var.i).setProgress(ew7Var.n, ew7Var.o, ew7Var.p);
        IconCompat iconCompat = ew7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : t0f.a(iconCompat, context));
        builder.setSubText(ew7Var.m).setUsesChronometer(false).setPriority(ew7Var.j);
        ArrayList arrayList6 = ew7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            tv7 tv7Var = (tv7) obj;
            IconCompat a = tv7Var.a();
            byte b = tv7Var.f;
            boolean z = tv7Var.d;
            Bundle bundle = tv7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? t0f.a(a, context2) : context2, tv7Var.h, tv7Var.i);
            si9[] si9VarArr = tv7Var.c;
            if (si9VarArr != null) {
                RemoteInput[] a2 = si9.a(si9VarArr);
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
            bundle2.putBoolean("android.support.action.showsUserInterface", tv7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = ew7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(ew7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(ew7Var.t);
        ((Notification.Builder) this.c).setGroup(ew7Var.q);
        ((Notification.Builder) this.c).setSortKey(ew7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(ew7Var.r);
        this.a = ew7Var.C;
        ((Notification.Builder) this.c).setCategory(ew7Var.u);
        ((Notification.Builder) this.c).setColor(ew7Var.w);
        ((Notification.Builder) this.c).setVisibility(ew7Var.x);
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
                    rf8 rf8Var = (rf8) obj2;
                    CharSequence charSequence = rf8Var.a;
                    String str2 = rf8Var.c;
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
            Bundle bundle4 = ew7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                ew7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                tv7 tv7Var2 = (tv7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = tv7Var2.a();
                Bundle bundle9 = tv7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", tv7Var2.h);
                bundle8.putParcelable("actionIntent", tv7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, tv7Var2.d);
                bundle8.putBundle("extras", bundle10);
                si9[] si9VarArr2 = tv7Var2.c;
                if (si9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[si9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < si9VarArr2.length) {
                        si9 si9Var = si9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        si9Var.getClass();
                        si9[] si9VarArr3 = si9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", si9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", si9Var.b);
                        HashSet hashSet = si9Var.c;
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
                        si9VarArr2 = si9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", tv7Var2.e);
                bundle8.putInt("semanticAction", tv7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = ew7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                ew7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(ew7Var.v);
            ui0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            yw5.h((Notification.Builder) this.c);
            yw5.j((Notification.Builder) this.c);
            yw5.k((Notification.Builder) this.c, ew7Var.z);
            yw5.l((Notification.Builder) this.c, ew7Var.B);
            yw5.i((Notification.Builder) this.c, ew7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(ew7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        rf8 rf8Var2 = (rf8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        rf8Var2.getClass();
                        gp.a(builder3, gp.G(rf8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                td.p((Notification.Builder) this.c, ew7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                cw7 cw7Var = ew7Var.E;
                if (cw7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = bw7.a(cw7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = aw7.a(cw7Var);
                    }
                    td.r(builder4, bubbleMetadata2);
                    sk6Var = ew7Var.A;
                    if (sk6Var == null) {
                        td.v((Notification.Builder) this.c, sk6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                td.r(builder4, bubbleMetadata2);
                sk6Var = ew7Var.A;
                if (sk6Var == null) {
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

    @Override // t87
    public final boolean a() {
        return true;
    }

    @Override // t87
    public final void b(kva kvaVar, t7 t7Var) {
        this.a = kvaVar != null;
    }

    @Override // t87
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // hrd
    public final ArrayList d(sw5 sw5Var) {
        Bitmap createBitmap;
        if (((u2e) this.e) == null) {
            zzb();
        }
        if (((u2e) this.e) == null) {
            throw new an7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = sw5Var.a;
        j7f.h(bitmap);
        int i = sw5Var.d;
        int i2 = sw5Var.b;
        int i3 = sw5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            u2e u2eVar = (u2e) this.e;
            j7f.h(u2eVar);
            hz7 hz7Var = new hz7(createBitmap);
            Parcel R = u2eVar.R();
            int i4 = mwd.a;
            R.writeStrongBinder(hz7Var);
            R.writeInt(1);
            int r = m9f.r(R, 20293);
            m9f.q(R, 2, 4);
            R.writeInt(-1);
            m9f.s(R, r);
            Parcel T = u2eVar.T(R, 1);
            tre[] treVarArr = (tre[]) T.createTypedArray(tre.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (tre treVar : treVarArr) {
                arrayList.add(new rs5(treVar.c, treVar.d, treVar.b, treVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new an7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // t87
    public final boolean e() {
        return false;
    }

    @Override // t87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // t87
    public final boolean g() {
        return true;
    }

    @Override // t87
    public final int getButtonsGlassBackgroundColor() {
        xm0 xm0Var = (xm0) ((h15) this.d).b;
        return xm0Var.a(xm0Var.e);
    }

    @Override // t87
    public final jm0 getButtonsGlassColorProvider() {
        return (h15) this.d;
    }

    @Override // t87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // t87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // t87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // t87
    public final jm0 getMenuGlassColorProvider() {
        return (h15) this.d;
    }

    @Override // t87
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // t87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // t87
    public final yxb getMenuResourcesProvider() {
        return ((i15) this.e).d;
    }

    @Override // t87
    public final int getMenuRise() {
        return 0;
    }

    @Override // t87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // t87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // t87
    public final View getMenuView() {
        return null;
    }

    @Override // t87
    public final kva getOpenMenuOverlay() {
        if (this.a) {
            return (kva) this.c;
        }
        return null;
    }

    @Override // t87
    public final boolean h() {
        return true;
    }

    @Override // t87
    public final boolean i() {
        return false;
    }

    @Override // t87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // t87
    public final rm0 k(kva kvaVar) {
        rm0 c = ((i15) this.e).c.e.c(kvaVar, null, false);
        c.q((h15) this.d);
        ct8.s(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override // t87
    public final boolean l() {
        return false;
    }

    @Override // t87
    public final void setMenuGlassFrostedProgress(float f2) {
        j55 j55Var = ((i15) this.e).c.f;
        if (j55Var != null) {
            j55Var.j(f2);
        }
        ((h15) this.d).a = f2;
    }

    @Override // hrd
    public final void zzb() {
        ple x8eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((u2e) this.e) == null) {
            try {
                IBinder b = vv3.c(context, vv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = fee.b;
                if (b == null) {
                    x8eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    x8eVar = queryLocalInterface instanceof ple ? (ple) queryLocalInterface : new x8e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                u2e Z = ((x8e) x8eVar).Z(new hz7(context), (g2f) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                m28.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new an7("Failed to create legacy image labeler.", e);
            } catch (sv3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new an7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                m28.a(context);
                this.a = true;
            }
        }
    }

    @Override // hrd
    public final void zzc() {
        u2e u2eVar = (u2e) this.e;
        if (u2eVar != null) {
            try {
                u2eVar.V(u2eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, us5 us5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new g2f(1, -1, us5Var.a, 1);
        e65.b.getClass();
        this.d = x65.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(bb4 bb4Var, hs4 hs4Var, c3c c3cVar, utf utfVar, boolean z) {
        this.b = bb4Var;
        this.c = hs4Var;
        this.d = c3cVar;
        this.e = utfVar;
        this.a = z;
    }

    public z41(i15 i15Var, LinearLayout linearLayout, kva kvaVar) {
        this.e = i15Var;
        this.d = new h15(q4e.l(i15Var.d));
        this.b = linearLayout;
        this.c = kvaVar;
    }
}
