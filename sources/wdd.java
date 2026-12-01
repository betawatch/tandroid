// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
