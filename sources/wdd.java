// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wdd implements bb8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ qob b;

    public wdd(qob qobVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(qobVar);
        this.b = qobVar;
    }

    @Override // bb8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
