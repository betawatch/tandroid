// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class vla extends i9 {
    public final /* synthetic */ wla c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vla(wla wlaVar, Context context, ua3 ua3Var) {
        super(context, ua3Var, false);
        this.c = wlaVar;
    }

    @Override // i9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(gr2.f(0.18f, -16777216, -1));
        wla wlaVar = this.c;
        ema emaVar = wlaVar.y;
        dma dmaVar = emaVar.I;
        final byte b2 = 0;
        boolean z = dmaVar != null && dmaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : emaVar.S.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, qo6.M0(z ? 2131744816 : 2131744817, null), false, emaVar.s);
        if (!emaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: ula
            public final /* synthetic */ vla b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                vla vlaVar = this.b;
                switch (b3) {
                    case 0:
                        ema emaVar2 = vlaVar.c.y;
                        sla slaVar = emaVar2.S;
                        if (!slaVar.a) {
                            sla slaVar2 = emaVar2.Q;
                            if (slaVar2 != null) {
                                slaVar.a = true;
                                slaVar2.a = true;
                            } else {
                                slaVar.a = true;
                            }
                            emaVar2.g(true);
                            emaVar2.e();
                            emaVar2.R.a(emaVar2);
                        }
                        vla vlaVar2 = emaVar2.f;
                        if (vlaVar2 != null) {
                            vlaVar2.a();
                            break;
                        }
                        break;
                    default:
                        ema emaVar3 = vlaVar.c.y;
                        sla slaVar3 = emaVar3.S;
                        if (slaVar3.a) {
                            sla slaVar4 = emaVar3.Q;
                            if (slaVar4 != null) {
                                slaVar3.a = false;
                                slaVar4.a = false;
                            } else {
                                slaVar3.a = false;
                            }
                            emaVar3.g(true);
                            emaVar3.e();
                            emaVar3.R.a(emaVar3);
                        }
                        vla vlaVar3 = emaVar3.f;
                        if (vlaVar3 != null) {
                            vlaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !emaVar.S.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, qo6.M0(2131744815, null), false, emaVar.s);
        if (emaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: ula
            public final /* synthetic */ vla b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                vla vlaVar = this.b;
                switch (b3) {
                    case 0:
                        ema emaVar2 = vlaVar.c.y;
                        sla slaVar = emaVar2.S;
                        if (!slaVar.a) {
                            sla slaVar2 = emaVar2.Q;
                            if (slaVar2 != null) {
                                slaVar.a = true;
                                slaVar2.a = true;
                            } else {
                                slaVar.a = true;
                            }
                            emaVar2.g(true);
                            emaVar2.e();
                            emaVar2.R.a(emaVar2);
                        }
                        vla vlaVar2 = emaVar2.f;
                        if (vlaVar2 != null) {
                            vlaVar2.a();
                            break;
                        }
                        break;
                    default:
                        ema emaVar3 = vlaVar.c.y;
                        sla slaVar3 = emaVar3.S;
                        if (slaVar3.a) {
                            sla slaVar4 = emaVar3.Q;
                            if (slaVar4 != null) {
                                slaVar3.a = false;
                                slaVar4.a = false;
                            } else {
                                slaVar3.a = false;
                            }
                            emaVar3.g(true);
                            emaVar3.e();
                            emaVar3.R.a(emaVar3);
                        }
                        vla vlaVar3 = emaVar3.f;
                        if (vlaVar3 != null) {
                            vlaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(ord.B8, emaVar.s, wlaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, tzg.o(-1, 8));
        String M0 = qo6.M0(z ? 2131743952 : 2131743895, null);
        ua3 ua3Var = emaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        qsd.X(textView, ord.d5, ua3Var);
        textView.setPadding(an.M(13.0f), an.M(8.0f), an.M(13.0f), an.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(an.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, tzg.o(-1, -2));
    }
}
