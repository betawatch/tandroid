// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class z53 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z53(jkb jkbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = jkbVar;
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
                jkb jkbVar = (jkb) this.b;
                if (!jkbVar.b || (cursor = jkbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                jkbVar.a = jkbVar.c.requery();
                return;
            case 1:
                gl.d3(new lj4(this, (byte) 14));
                return;
            default:
                bgd bgdVar = (bgd) this.b;
                synchronized (bgdVar.d) {
                    bgdVar.e = null;
                }
                ((bgd) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z53(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
