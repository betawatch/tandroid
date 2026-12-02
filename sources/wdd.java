// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
