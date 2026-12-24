// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class z59 extends ai9 {
    public final Context c;
    public final /* synthetic */ b69 d;

    public z59(b69 b69Var, Context context) {
        this.d = b69Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int b = cj9Var.b();
        b69 b69Var = this.d;
        if (b == b69Var.G) {
            return b69Var.r;
        }
        if (cj9Var.b() == b69Var.Y) {
            return true;
        }
        switch (cj9Var.f) {
        }
        return b69Var.r;
    }

    @Override // gi9
    public final int b() {
        return this.d.a0;
    }

    @Override // gi9
    public final int d(int i) {
        b69 b69Var = this.d;
        if (i == b69Var.x || i == b69Var.M || i == b69Var.V || i == b69Var.R) {
            return 0;
        }
        if (i == b69Var.H || i == b69Var.I || i == b69Var.K || i == b69Var.J || i == b69Var.S || i == b69Var.T || i == b69Var.Y) {
            return 1;
        }
        if (i == b69Var.P || i == b69Var.X || i == b69Var.L || i == b69Var.U) {
            return 2;
        }
        if (i == b69Var.W) {
            return 3;
        }
        if (i == b69Var.N || i == b69Var.O) {
            return 4;
        }
        if (i == b69Var.y) {
            return 5;
        }
        if (i == b69Var.E || i == b69Var.Z) {
            return 6;
        }
        return (i == b69Var.F || i == b69Var.G || i == b69Var.Q) ? 7 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        b69 b69Var = this.d;
        k0c k0cVar = b69Var.e;
        long j = b69Var.h;
        long j2 = b69Var.f;
        int i8 = cj9Var.f;
        View view = cj9Var.a;
        switch (i8) {
            case 0:
                jm5 jm5Var = (jm5) view;
                if (i != b69Var.x) {
                    if (i != b69Var.M) {
                        if (i != b69Var.V) {
                            if (i == b69Var.R) {
                                jm5Var.setText(wi6.M0(2131742752, null));
                                break;
                            }
                        } else {
                            jm5Var.setText(wi6.M0(2131747497, null));
                            break;
                        }
                    } else {
                        jm5Var.setText(wi6.M0(2131746231, null));
                        break;
                    }
                } else {
                    jm5Var.setText(wi6.M0(2131750388, null));
                    break;
                }
                break;
            case 1:
                fzb fzbVar = (fzb) view;
                String p = vy7.p(j2, j, false);
                i2 = ((e) b69Var).currentAccount;
                SharedPreferences sharedPreferences = pk7.u1(i2).Z3;
                if (i != b69Var.Y) {
                    r1c.X(fzbVar.getTextView(), p0c.A6, k0cVar);
                    if (i != b69Var.H) {
                        if (i != b69Var.S) {
                            if (i != b69Var.I) {
                                if (i != b69Var.K) {
                                    if (i != b69Var.J) {
                                        if (i == b69Var.T) {
                                            int g = j47.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            fzbVar.c(wi6.M0(2131743091, null), wi6.M0(2131748392, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        fzbVar.c(wi6.M0(2131743091, null), wi6.M0(2131743089, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    fzbVar.c(wi6.M0(2131743091, null), wi6.M0(2131744950, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                fzbVar.c(wi6.M0(2131743091, null), wi6.M0(2131743090, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = j47.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = j47.g("smart_delay_", p, sharedPreferences, xw7.J2);
                                        if (g2 != 0) {
                                            fzbVar.c(wi6.M0(2131744855, null), wi6.a0("SmartNotificationsInfo", null, 2131744853, Integer.valueOf(g2), wi6.G(g3 / 60, "Minutes", new Object[0])), false, b69Var.K != -1);
                                            break;
                                        } else {
                                            fzbVar.c(wi6.M0(2131744855, null), wi6.M0(2131744854, null), false, b69Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = j47.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        fzbVar.c(wi6.M0(2131747499, null), wi6.M0(2131747474, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    fzbVar.c(wi6.M0(2131747499, null), wi6.M0(2131747475, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                fzbVar.c(wi6.M0(2131747499, null), wi6.M0(2131747473, null), false, false);
                                                break;
                                            }
                                        } else {
                                            fzbVar.c(wi6.M0(2131747499, null), wi6.M0(2131747472, null), false, false);
                                            break;
                                        }
                                    } else {
                                        fzbVar.c(wi6.M0(2131747499, null), wi6.M0(2131747476, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = j47.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = wi6.M0(2131743091, null);
                                                String M03 = wi6.M0(2131748392, null);
                                                if (b69Var.J == -1 && b69Var.K == -1) {
                                                    r11 = false;
                                                }
                                                fzbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = wi6.M0(2131743091, null);
                                            String M05 = wi6.M0(2131743089, null);
                                            if (b69Var.J == -1 && b69Var.K == -1) {
                                                r11 = false;
                                            }
                                            fzbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = wi6.M0(2131743091, null);
                                        String M07 = wi6.M0(2131744950, null);
                                        if (b69Var.J == -1 && b69Var.K == -1) {
                                            r11 = false;
                                        }
                                        fzbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = wi6.M0(2131743091, null);
                                    String M09 = wi6.M0(2131743090, null);
                                    if (b69Var.J == -1 && b69Var.K == -1) {
                                        r11 = false;
                                    }
                                    fzbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(o40.j("ringtone_", p), wi6.M0(2131751555, null));
                            if (string.equals("NoSound")) {
                                string = wi6.M0(2131747748, null);
                            }
                            fzbVar.c(wi6.M0(2131742714, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(o40.j("sound_", p), wi6.M0(2131744835, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = b69Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? wi6.M0(2131751635, null) : nz7.g0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = wi6.M0(2131747748, null);
                        } else if (string2.equals("Default")) {
                            string2 = wi6.M0(2131744835, null);
                        }
                        fzbVar.c(wi6.M0(2131744838, null), string2, false, true);
                        break;
                    }
                } else {
                    fzbVar.b(wi6.M0(2131745693, null), false);
                    r1c.X(fzbVar.getTextView(), p0c.k7, k0cVar);
                    break;
                }
                break;
            case 2:
                wxb wxbVar = (wxb) view;
                wxbVar.setFixedSize(0);
                if (i != b69Var.P) {
                    if (i != b69Var.X) {
                        if (i != b69Var.L) {
                            if (i == b69Var.U) {
                                wxbVar.setText(wi6.M0(2131742717, null));
                                break;
                            }
                        } else if (b69Var.K != -1) {
                            wxbVar.setText(wi6.M0(2131746463, null));
                            break;
                        } else {
                            wxbVar.setText("");
                            break;
                        }
                    } else {
                        wxbVar.setText(wi6.M0(2131747495, null));
                        break;
                    }
                } else {
                    wxbVar.setText(wi6.M0(2131746230, null));
                    break;
                }
                break;
            case 3:
                mxb mxbVar = (mxb) view;
                String p2 = vy7.p(j2, j, false);
                i3 = ((e) b69Var).currentAccount;
                SharedPreferences sharedPreferences2 = pk7.u1(i3).Z3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? j47.g("color_", p2, sharedPreferences2, -16776961) : qi3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (mxb.f[i9] == g6) {
                            g6 = mxb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                mxbVar.b(g6, wi6.M0(2131747496, null), false);
                break;
            case 4:
                jd9 jd9Var = (jd9) view;
                i4 = ((e) b69Var).currentAccount;
                SharedPreferences sharedPreferences3 = pk7.u1(i4).Z3;
                int g7 = j47.g("popup_", vy7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(qi3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != b69Var.N) {
                    if (i == b69Var.O) {
                        jd9Var.c(wi6.M0(2131746692, null), g7 == 2, false);
                        jd9Var.setTag(2);
                        break;
                    }
                } else {
                    jd9Var.c(wi6.M0(2131746691, null), g7 == 1, true);
                    jd9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                vnc vncVar = (vnc) view;
                if (qi3.D(j2)) {
                    i6 = ((e) b69Var).currentAccount;
                    M0 = pk7.u1(i6).Z1(Long.valueOf(j2));
                } else {
                    i5 = ((e) b69Var).currentAccount;
                    M0 = pk7.u1(i5).M0(Long.valueOf(-j2));
                }
                vncVar.a(null, M0);
                break;
            case 6:
                aoa aoaVar = (aoa) view;
                boolean z = i > 0;
                r11 = i < b69Var.a0 - 1;
                if (aoaVar.c != z || aoaVar.d != r11) {
                    aoaVar.c = z;
                    aoaVar.d = r11;
                    int i10 = aoaVar.b;
                    if (i10 != 0) {
                        aoaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        aoaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                kxb kxbVar = (kxb) view;
                i7 = ((e) b69Var).currentAccount;
                SharedPreferences sharedPreferences4 = pk7.u1(i7).Z3;
                if (i != b69Var.F) {
                    if (i != b69Var.G) {
                        if (i == b69Var.Q) {
                            String j4 = o40.j("stories_", vy7.p(j2, j, false));
                            if (b69Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            kxbVar.f(wi6.M0(2131744225, null), sharedPreferences4.getBoolean(j4, r12), true);
                            break;
                        }
                    } else {
                        String p3 = vy7.p(j2, j, false);
                        kxbVar.f(wi6.M0(2131748206, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    kxbVar.f(wi6.M0(2131747517, null), b69Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View jm5Var;
        k0c k0cVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                jm5Var = new jm5(context, k0cVar);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
            case 1:
                jm5Var = new fzb(0, k0cVar, context);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
            case 2:
                jm5Var = new wxb(context, k0cVar);
                break;
            case 3:
                jm5Var = new mxb(context, k0cVar);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
            case 4:
                jm5Var = new jd9(context, k0cVar);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
            case 5:
                jm5Var = new vnc(context, k0cVar);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
            case 6:
                jm5Var = new aoa(context, (nu9) null);
                break;
            default:
                jm5Var = new kxb(context, k0cVar);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
        }
        return j47.h(jm5Var, jm5Var, -1, -2);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        int i = cj9Var.f;
        View view = cj9Var.a;
        b69 b69Var = this.d;
        if (i == 0) {
            ((jm5) view).a(null, b69Var.r);
            return;
        }
        if (i == 1) {
            fzb fzbVar = (fzb) view;
            if (cj9Var.b() == b69Var.Y) {
                fzbVar.a(null, true);
                return;
            } else {
                fzbVar.a(null, b69Var.r);
                return;
            }
        }
        if (i == 2) {
            ((wxb) view).c(null, b69Var.r);
            return;
        }
        if (i == 3) {
            ((mxb) view).a(null, b69Var.r);
            return;
        }
        if (i == 4) {
            ((jd9) view).b(null, b69Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        kxb kxbVar = (kxb) view;
        if (cj9Var.b() == b69Var.G) {
            kxbVar.e(null, b69Var.r);
        } else if (cj9Var.b() == b69Var.Q) {
            kxbVar.e(null, b69Var.r);
        } else {
            kxbVar.e(null, true);
        }
    }
}
