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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class w41 implements y97, tud {
    public static final b31 f = new b31();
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
    public w41(kx7 kx7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        hl6 hl6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = kx7Var;
        Context context = kx7Var.a;
        ArrayList arrayList3 = kx7Var.G;
        ArrayList arrayList4 = kx7Var.c;
        ArrayList arrayList5 = kx7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = mx5.a(context, kx7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = kx7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(kx7Var.e).setContentText(kx7Var.f).setContentInfo(null).setContentIntent(kx7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(kx7Var.i).setProgress(kx7Var.n, kx7Var.o, kx7Var.p);
        IconCompat iconCompat = kx7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : e4f.a(iconCompat, context));
        builder.setSubText(kx7Var.m).setUsesChronometer(false).setPriority(kx7Var.j);
        ArrayList arrayList6 = kx7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            zw7 zw7Var = (zw7) obj;
            IconCompat a = zw7Var.a();
            byte b = zw7Var.f;
            boolean z = zw7Var.d;
            Bundle bundle = zw7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? e4f.a(a, context2) : context2, zw7Var.h, zw7Var.i);
            qk9[] qk9VarArr = zw7Var.c;
            if (qk9VarArr != null) {
                RemoteInput[] a2 = qk9.a(qk9VarArr);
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
            bundle2.putBoolean("android.support.action.showsUserInterface", zw7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = kx7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(kx7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(kx7Var.t);
        ((Notification.Builder) this.c).setGroup(kx7Var.q);
        ((Notification.Builder) this.c).setSortKey(kx7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(kx7Var.r);
        this.a = kx7Var.C;
        ((Notification.Builder) this.c).setCategory(kx7Var.u);
        ((Notification.Builder) this.c).setColor(kx7Var.w);
        ((Notification.Builder) this.c).setVisibility(kx7Var.x);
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
                    ih8 ih8Var = (ih8) obj2;
                    CharSequence charSequence = ih8Var.a;
                    String str2 = ih8Var.c;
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
            Bundle bundle4 = kx7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                kx7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                zw7 zw7Var2 = (zw7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = zw7Var2.a();
                Bundle bundle9 = zw7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", zw7Var2.h);
                bundle8.putParcelable("actionIntent", zw7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, zw7Var2.d);
                bundle8.putBundle("extras", bundle10);
                qk9[] qk9VarArr2 = zw7Var2.c;
                if (qk9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[qk9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < qk9VarArr2.length) {
                        qk9 qk9Var = qk9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        qk9Var.getClass();
                        qk9[] qk9VarArr3 = qk9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", qk9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", qk9Var.b);
                        HashSet hashSet = qk9Var.c;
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
                        qk9VarArr2 = qk9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", zw7Var2.e);
                bundle8.putInt("semanticAction", zw7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = kx7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                kx7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(kx7Var.v);
            ui0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            mx5.h((Notification.Builder) this.c);
            mx5.j((Notification.Builder) this.c);
            mx5.k((Notification.Builder) this.c, kx7Var.z);
            mx5.l((Notification.Builder) this.c, kx7Var.B);
            mx5.i((Notification.Builder) this.c, kx7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(kx7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        ih8 ih8Var2 = (ih8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        ih8Var2.getClass();
                        gp.a(builder3, gp.G(ih8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                td.p((Notification.Builder) this.c, kx7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                ix7 ix7Var = kx7Var.E;
                if (ix7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = hx7.a(ix7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = gx7.a(ix7Var);
                    }
                    td.r(builder4, bubbleMetadata2);
                    hl6Var = kx7Var.A;
                    if (hl6Var == null) {
                        td.v((Notification.Builder) this.c, hl6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                td.r(builder4, bubbleMetadata2);
                hl6Var = kx7Var.A;
                if (hl6Var == null) {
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

    @Override // y97
    public final boolean a() {
        return true;
    }

    @Override // y97
    public final void b(mxa mxaVar, t7 t7Var) {
        this.a = mxaVar != null;
    }

    @Override // y97
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // tud
    public final ArrayList d(fx5 fx5Var) {
        Bitmap createBitmap;
        if (((h6e) this.e) == null) {
            zzb();
        }
        if (((h6e) this.e) == null) {
            throw new fo7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = fx5Var.a;
        saf.h(bitmap);
        int i = fx5Var.d;
        int i2 = fx5Var.b;
        int i3 = fx5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            h6e h6eVar = (h6e) this.e;
            saf.h(h6eVar);
            o08 o08Var = new o08(createBitmap);
            Parcel R = h6eVar.R();
            int i4 = a0e.a;
            R.writeStrongBinder(o08Var);
            R.writeInt(1);
            int r = vcf.r(R, 20293);
            vcf.q(R, 2, 4);
            R.writeInt(-1);
            vcf.s(R, r);
            Parcel T = h6eVar.T(R, 1);
            fve[] fveVarArr = (fve[]) T.createTypedArray(fve.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (fve fveVar : fveVarArr) {
                arrayList.add(new ft5(fveVar.c, fveVar.d, fveVar.b, fveVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new fo7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // y97
    public final boolean e() {
        return false;
    }

    @Override // y97
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // y97
    public final boolean g() {
        return true;
    }

    @Override // y97
    public final int getButtonsGlassBackgroundColor() {
        vm0 vm0Var = (vm0) ((r15) this.d).b;
        return vm0Var.a(vm0Var.e);
    }

    @Override // y97
    public final im0 getButtonsGlassColorProvider() {
        return (r15) this.d;
    }

    @Override // y97
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // y97
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // y97
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // y97
    public final im0 getMenuGlassColorProvider() {
        return (r15) this.d;
    }

    @Override // y97
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // y97
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y97
    public final k0c getMenuResourcesProvider() {
        return ((s15) this.e).d;
    }

    @Override // y97
    public final int getMenuRise() {
        return 0;
    }

    @Override // y97
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // y97
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // y97
    public final View getMenuView() {
        return null;
    }

    @Override // y97
    public final mxa getOpenMenuOverlay() {
        if (this.a) {
            return (mxa) this.c;
        }
        return null;
    }

    @Override // y97
    public final boolean h() {
        return true;
    }

    @Override // y97
    public final boolean i() {
        return false;
    }

    @Override // y97
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // y97
    public final qm0 k(mxa mxaVar) {
        qm0 c = ((s15) this.e).c.e.c(mxaVar, null, false);
        c.q((r15) this.d);
        vu8.s(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override // y97
    public final boolean l() {
        return false;
    }

    @Override // y97
    public final void setMenuGlassFrostedProgress(float f2) {
        v55 v55Var = ((s15) this.e).c.f;
        if (v55Var != null) {
            v55Var.l(f2);
        }
        ((r15) this.d).a = f2;
    }

    @Override // tud
    public final void zzb() {
        cpe jceVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((h6e) this.e) == null) {
            try {
                IBinder b = xv3.c(context, xv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = she.b;
                if (b == null) {
                    jceVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    jceVar = queryLocalInterface instanceof cpe ? (cpe) queryLocalInterface : new jce(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                h6e Z = ((jce) jceVar).Z(new o08(context), (t5f) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                c48.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new fo7("Failed to create legacy image labeler.", e);
            } catch (uv3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new fo7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                c48.a(context);
                this.a = true;
            }
        }
    }

    @Override // tud
    public final void zzc() {
        h6e h6eVar = (h6e) this.e;
        if (h6eVar != null) {
            try {
                h6eVar.V(h6eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public w41(Context context, it5 it5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new t5f(1, -1, it5Var.a, 1);
        p65.b.getClass();
        this.d = i75.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public w41(za4 za4Var, is4 is4Var, w5c w5cVar, gxf gxfVar, boolean z) {
        this.b = za4Var;
        this.c = is4Var;
        this.d = w5cVar;
        this.e = gxfVar;
        this.a = z;
    }

    public w41(s15 s15Var, LinearLayout linearLayout, mxa mxaVar) {
        this.e = s15Var;
        this.d = new r15(v7e.m(s15Var.d));
        this.b = linearLayout;
        this.c = mxaVar;
    }
}
