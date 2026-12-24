// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v93 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v93(pzb pzbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = pzbVar;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                pzb pzbVar = (pzb) this.b;
                if (!pzbVar.b || (cursor = pzbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                pzbVar.a = pzbVar.c.requery();
                return;
            case 1:
                cn.g3(new dp4(this, (byte) 20));
                return;
            default:
                nyd nydVar = (nyd) this.b;
                synchronized (nydVar.d) {
                    nydVar.e = null;
                }
                ((nyd) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v93(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
