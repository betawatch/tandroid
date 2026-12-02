// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x1b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z1b b;

    public /* synthetic */ x1b(z1b z1bVar, byte b) {
        this.a = b;
        this.b = z1bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final z1b z1bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: y1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        z1b z1bVar2 = z1bVar;
                        switch (b3) {
                            case 0:
                                long j = z1bVar2.b;
                                int i = z1bVar2.a;
                                ArrayList arrayList = z1bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        z1bVar2.j();
                                        z1bVar2.d = true;
                                        z1bVar2.c = false;
                                        or7.f(i).k(or7.I3, Long.valueOf(j), z1bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    z1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (z1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            a2b a2bVar = new a2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            a2bVar.c = true;
                                            a2bVar.d = i3;
                                            z1bVar2.h.put(Integer.valueOf(i3), a2bVar);
                                        }
                                    }
                                    z1bVar2.d = true;
                                    z1bVar2.c = false;
                                    or7.f(i).k(or7.I3, Long.valueOf(j), z1bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = z1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        z1bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    z1bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = z1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        z1bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: y1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        z1b z1bVar2 = z1bVar;
                        switch (b32) {
                            case 0:
                                long j = z1bVar2.b;
                                int i = z1bVar2.a;
                                ArrayList arrayList = z1bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        z1bVar2.j();
                                        z1bVar2.d = true;
                                        z1bVar2.c = false;
                                        or7.f(i).k(or7.I3, Long.valueOf(j), z1bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    z1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (z1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            a2b a2bVar = new a2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            a2bVar.c = true;
                                            a2bVar.d = i3;
                                            z1bVar2.h.put(Integer.valueOf(i3), a2bVar);
                                        }
                                    }
                                    z1bVar2.d = true;
                                    z1bVar2.c = false;
                                    or7.f(i).k(or7.I3, Long.valueOf(j), z1bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = z1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        z1bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    z1bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = z1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        z1bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                z1bVar.getClass();
                final byte b4 = 2;
                gl.d3(new Runnable() { // from class: y1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        z1b z1bVar2 = z1bVar;
                        switch (b32) {
                            case 0:
                                long j = z1bVar2.b;
                                int i = z1bVar2.a;
                                ArrayList arrayList = z1bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        z1bVar2.j();
                                        z1bVar2.d = true;
                                        z1bVar2.c = false;
                                        or7.f(i).k(or7.I3, Long.valueOf(j), z1bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    z1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (z1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            a2b a2bVar = new a2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            a2bVar.c = true;
                                            a2bVar.d = i3;
                                            z1bVar2.h.put(Integer.valueOf(i3), a2bVar);
                                        }
                                    }
                                    z1bVar2.d = true;
                                    z1bVar2.c = false;
                                    or7.f(i).k(or7.I3, Long.valueOf(j), z1bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = z1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        z1bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    z1bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = z1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        z1bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
