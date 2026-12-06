// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class y00 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ z00 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y00(z00 z00Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = z00Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.o();
    }
}
