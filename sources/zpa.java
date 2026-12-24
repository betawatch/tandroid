// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zpa {
    public String e;
    public String f;
    public String g;
    public long h;
    public long i;
    public int j;
    public double k;
    public long l;
    public long m;
    public final /* synthetic */ eqa o;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final ArrayList d = new ArrayList();
    public int n = ConnectionsManager.DEFAULT_DATACENTER_ID;

    public zpa(eqa eqaVar) {
        this.o = eqaVar;
    }

    public final void a(String str, long j, float f) {
        this.b.put(str, Float.valueOf(f));
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.c;
        hashMap.put(str, valueOf);
        this.i = 0L;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            this.i = ((Long) ((Map.Entry) it.next()).getValue()).longValue() + this.i;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.i;
        if (j2 != this.m) {
            if (elapsedRealtime != this.l) {
                double d = (j2 - r0) / ((elapsedRealtime - r2) / 1000.0d);
                double d2 = this.k;
                if (d2 == 0.0d) {
                    this.k = d;
                } else {
                    d = (d * 0.01d) + (0.99d * d2);
                    this.k = d;
                }
                this.n = (int) (((this.h - j2) * 1000) / d);
                this.m = j2;
                this.l = elapsedRealtime;
            }
        }
        int i = (int) ((j2 / this.h) * 100.0f);
        if (this.j != i) {
            this.j = i;
            this.o.getNotificationCenter().k(j38.y1, this.e);
        }
    }

    public final void b() {
        TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet = new TLMethod_stickers_createStickerSet();
        tLMethod_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
        tLMethod_stickers_createStickerSet.title = this.f;
        tLMethod_stickers_createStickerSet.short_name = this.e;
        String str = this.g;
        if (str != null) {
            tLMethod_stickers_createStickerSet.software = str;
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = ((xpa) arrayList.get(i)).f;
            if (tL_inputStickerSetItem != null) {
                tLMethod_stickers_createStickerSet.stickers.add(tL_inputStickerSetItem);
            }
        }
        this.o.getConnectionsManager().sendRequest(tLMethod_stickers_createStickerSet, new ypa(this, tLMethod_stickers_createStickerSet));
    }
}
