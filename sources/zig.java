// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zig extends xcg {
    public volatile int b;
    public final /* synthetic */ WearAuthListenerService c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zig(WearAuthListenerService wearAuthListenerService) {
        super("com.google.android.gms.wearable.internal.IWearableListener", (byte) 12);
        this.c = wearAuthListenerService;
        this.b = -1;
    }

    public final boolean T(Runnable runnable, String str, Object obj) {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", String.format("%s: %s %s", str, this.c.a.toString(), obj));
        }
        int callingUid = Binder.getCallingUid();
        if (callingUid != this.b) {
            if (czh.a(this.c).b() && aei.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else {
                if (!aei.a(this.c, callingUid)) {
                    Log.e("WearableLS", "Caller is not GooglePlayServices; caller UID: " + callingUid);
                    return false;
                }
                this.b = callingUid;
            }
        }
        synchronized (this.c.f) {
            WearAuthListenerService wearAuthListenerService = this.c;
            if (wearAuthListenerService.h) {
                return false;
            }
            wearAuthListenerService.b.post(runnable);
            return true;
        }
    }

    @Override // xcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        ebh ebhVar;
        byte b = 23;
        byte b2 = 13;
        if (i == 13) {
            tih tihVar = (tih) qug.a(parcel, tih.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                ebhVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                ebhVar = queryLocalInterface instanceof ebh ? (ebh) queryLocalInterface : new ebh(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
            qug.b(parcel);
            T(new kv4(this, tihVar, ebhVar, b), "onRequestReceived", tihVar);
            return true;
        }
        if (i == 14) {
            qug.b(parcel);
            return true;
        }
        byte b3 = 21;
        boolean z = false;
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) qug.a(parcel, DataHolder.CREATOR);
                qug.b(parcel);
                Runnable cggVar = new cgg(this, dataHolder, b2);
                try {
                    String valueOf = String.valueOf(dataHolder);
                    int i2 = dataHolder.n;
                    StringBuilder sb = new StringBuilder();
                    sb.append(valueOf);
                    sb.append(", rows=");
                    sb.append(i2);
                    return !T(cggVar, "onDataItemChanged", sb.toString()) ? true : true;
                } finally {
                    dataHolder.close();
                }
            case 2:
                Object obj = (tih) qug.a(parcel, tih.CREATOR);
                qug.b(parcel);
                T(new hzg(this, obj, z, b3), "onMessageReceived", obj);
                return true;
            case 3:
                Object obj2 = (kmh) qug.a(parcel, kmh.CREATOR);
                qug.b(parcel);
                T(new yw((Binder) this, obj2, (byte) 17), "onPeerConnected", obj2);
                return true;
            case 4:
                Object obj3 = (kmh) qug.a(parcel, kmh.CREATOR);
                qug.b(parcel);
                T(new yw((Binder) this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                return true;
            case 5:
                Object createTypedArrayList = parcel.createTypedArrayList(kmh.CREATOR);
                qug.b(parcel);
                T(new yw((Binder) this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                return true;
            case 6:
                Object obj4 = (v9i) qug.a(parcel, v9i.CREATOR);
                qug.b(parcel);
                T(new yw(this, obj4, b3), "onNotificationReceived", obj4);
                return true;
            case 7:
                Object obj5 = (jqg) qug.a(parcel, jqg.CREATOR);
                qug.b(parcel);
                T(new hzg(this, obj5, z, b), "onChannelEvent", obj5);
                return true;
            case 8:
                Object obj6 = (img) qug.a(parcel, img.CREATOR);
                qug.b(parcel);
                T(new yw((Binder) this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                return true;
            case 9:
                Object obj7 = (cvh) qug.a(parcel, cvh.CREATOR);
                qug.b(parcel);
                T(new yw((Binder) this, obj7, (byte) 22), "onEntityUpdate", obj7);
                return true;
            default:
                return false;
        }
    }
}
