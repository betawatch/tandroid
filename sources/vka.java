// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vka extends i9 {
    public final /* synthetic */ wka c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vka(wka wkaVar, Context context, ta3 ta3Var) {
        super(context, ta3Var, false);
        this.c = wkaVar;
    }

    @Override // i9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(fr2.f(0.18f, -16777216, -1));
        wka wkaVar = this.c;
        ela elaVar = wkaVar.y;
        dla dlaVar = elaVar.I;
        final byte b2 = 0;
        boolean z = dlaVar != null && dlaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : elaVar.S.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, oo6.M0(z ? 2131744816 : 2131744817, null), false, elaVar.s);
        if (!elaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: uka
            public final /* synthetic */ vka b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                vka vkaVar = this.b;
                switch (b3) {
                    case 0:
                        ela elaVar2 = vkaVar.c.y;
                        ska skaVar = elaVar2.S;
                        if (!skaVar.a) {
                            ska skaVar2 = elaVar2.Q;
                            if (skaVar2 != null) {
                                skaVar.a = true;
                                skaVar2.a = true;
                            } else {
                                skaVar.a = true;
                            }
                            elaVar2.g(true);
                            elaVar2.e();
                            elaVar2.R.a(elaVar2);
                        }
                        vka vkaVar2 = elaVar2.f;
                        if (vkaVar2 != null) {
                            vkaVar2.a();
                            break;
                        }
                        break;
                    default:
                        ela elaVar3 = vkaVar.c.y;
                        ska skaVar3 = elaVar3.S;
                        if (skaVar3.a) {
                            ska skaVar4 = elaVar3.Q;
                            if (skaVar4 != null) {
                                skaVar3.a = false;
                                skaVar4.a = false;
                            } else {
                                skaVar3.a = false;
                            }
                            elaVar3.g(true);
                            elaVar3.e();
                            elaVar3.R.a(elaVar3);
                        }
                        vka vkaVar3 = elaVar3.f;
                        if (vkaVar3 != null) {
                            vkaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !elaVar.S.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, oo6.M0(2131744815, null), false, elaVar.s);
        if (elaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: uka
            public final /* synthetic */ vka b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                vka vkaVar = this.b;
                switch (b3) {
                    case 0:
                        ela elaVar2 = vkaVar.c.y;
                        ska skaVar = elaVar2.S;
                        if (!skaVar.a) {
                            ska skaVar2 = elaVar2.Q;
                            if (skaVar2 != null) {
                                skaVar.a = true;
                                skaVar2.a = true;
                            } else {
                                skaVar.a = true;
                            }
                            elaVar2.g(true);
                            elaVar2.e();
                            elaVar2.R.a(elaVar2);
                        }
                        vka vkaVar2 = elaVar2.f;
                        if (vkaVar2 != null) {
                            vkaVar2.a();
                            break;
                        }
                        break;
                    default:
                        ela elaVar3 = vkaVar.c.y;
                        ska skaVar3 = elaVar3.S;
                        if (skaVar3.a) {
                            ska skaVar4 = elaVar3.Q;
                            if (skaVar4 != null) {
                                skaVar3.a = false;
                                skaVar4.a = false;
                            } else {
                                skaVar3.a = false;
                            }
                            elaVar3.g(true);
                            elaVar3.e();
                            elaVar3.R.a(elaVar3);
                        }
                        vka vkaVar3 = elaVar3.f;
                        if (vkaVar3 != null) {
                            vkaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(fqd.B8, elaVar.s, wkaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, hyg.o(-1, 8));
        String M0 = oo6.M0(z ? 2131743952 : 2131743895, null);
        ta3 ta3Var = elaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        hrd.X(textView, fqd.d5, ta3Var);
        textView.setPadding(an.M(13.0f), an.M(8.0f), an.M(13.0f), an.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(an.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, hyg.o(-1, -2));
    }
}
