// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w63 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w63(xmb xmbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = xmbVar;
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
                xmb xmbVar = (xmb) this.b;
                if (!xmbVar.b || (cursor = xmbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                xmbVar.a = xmbVar.c.requery();
                return;
            case 1:
                ul.e3(new sk4(this, (byte) 14));
                return;
            default:
                uid uidVar = (uid) this.b;
                synchronized (uidVar.d) {
                    uidVar.e = null;
                }
                ((uid) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
