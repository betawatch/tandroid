// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y5g implements ef8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ cj9 b;

    public y5g(cj9 cj9Var, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(cj9Var);
        this.b = cj9Var;
    }

    @Override // ef8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
