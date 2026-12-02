// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
